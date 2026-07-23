package com.example.hostelcare.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Room;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.viewmodel.OwnerViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddRoomDialogFragment extends DialogFragment {

    private TextInputEditText etRoomNumber, etRoomName, etCapacity, etPrice, etDescription, etFurniture;
    private AutoCompleteTextView spinnerRoomType, spinnerPricingType;
    private CheckBox cbBathroom, cbAc;
    private OwnerViewModel viewModel;
    private SessionManager sessionManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_add_room, container, false);
        
        initViews(view);
        setupSpinners();
        
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);
        sessionManager = new SessionManager(requireContext());
        
        view.findViewById(R.id.btn_save_room).setOnClickListener(v -> saveRoom());
        view.findViewById(R.id.btn_cancel).setOnClickListener(v -> dismiss());
        
        return view;
    }

    private void initViews(View view) {
        etRoomNumber = view.findViewById(R.id.et_room_number);
        etRoomName = view.findViewById(R.id.et_room_name);
        etCapacity = view.findViewById(R.id.et_capacity);
        etPrice = view.findViewById(R.id.et_price);
        etDescription = view.findViewById(R.id.et_description);
        etFurniture = view.findViewById(R.id.et_furniture);
        spinnerRoomType = view.findViewById(R.id.spinner_room_type);
        spinnerPricingType = view.findViewById(R.id.spinner_pricing_type);
        cbBathroom = view.findViewById(R.id.cb_bathroom);
        cbAc = view.findViewById(R.id.cb_ac);
    }

    private void setupSpinners() {
        String[] roomTypes = {"Single", "Double", "Triple", "4 Bed", "Dormitory"};
        ArrayAdapter<String> adapterType = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, roomTypes);
        spinnerRoomType.setAdapter(adapterType);

        String[] pricingTypes = {"Daily", "Weekly", "Monthly", "Yearly"};
        ArrayAdapter<String> adapterPricing = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, pricingTypes);
        spinnerPricingType.setAdapter(adapterPricing);
    }

    private void saveRoom() {
        String roomNumber = etRoomNumber.getText().toString().trim();
        if (roomNumber.isEmpty()) {
            etRoomNumber.setError("Required");
            return;
        }

        Room room = new Room();
        room.setRoomNumber(roomNumber);
        room.setRoomName(etRoomName.getText().toString().trim());
        room.setType(spinnerRoomType.getText().toString());
        room.setPricingType(spinnerPricingType.getText().toString());
        
        try {
            room.setTotalCapacity(Integer.parseInt(etCapacity.getText().toString()));
            room.setAvailableBeds(room.getTotalCapacity());
            room.setPrice(Double.parseDouble(etPrice.getText().toString()));
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Invalid capacity or price", Toast.LENGTH_SHORT).show();
            return;
        }

        room.setHasAttachedBathroom(cbBathroom.isChecked());
        room.setAc(cbAc.isChecked());
        room.setFurniture(etFurniture.getText().toString().trim());
        room.setDescription(etDescription.getText().toString().trim());

        String token = sessionManager.getAuthToken();
        viewModel.addRoom(token, room).observe(getViewLifecycleOwner(), savedRoom -> {
            if (savedRoom != null) {
                Toast.makeText(getContext(), "Room added successfully", Toast.LENGTH_SHORT).show();
                dismiss();
                if (getTargetFragment() instanceof RoomsFragment) {
                    ((RoomsFragment) getTargetFragment()).loadRooms();
                }
            } else {
                Toast.makeText(getContext(), "Failed to add room", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }
}
