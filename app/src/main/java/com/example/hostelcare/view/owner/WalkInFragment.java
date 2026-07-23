package com.example.hostelcare.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.hostelcare.R;

public class WalkInFragment extends Fragment {
    
    private ViewGroup wizardContainer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_walkin_wizard, container, false);
        wizardContainer = root.findViewById(R.id.walkin_container);
        
        showStep1(inflater);
        
        return root;
    }

    private void showStep1(LayoutInflater inflater) {
        View view = inflater.inflate(R.layout.fragment_walkin_step1, wizardContainer, false);
        wizardContainer.removeAllViews();
        wizardContainer.addView(view);

        RadioGroup rgAge = view.findViewById(R.id.rg_age_group);
        View llParent = view.findViewById(R.id.ll_parent_details);
        View tilNid = view.findViewById(R.id.til_nid);

        rgAge.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rb_underage) {
                llParent.setVisibility(View.VISIBLE);
                tilNid.setVisibility(View.GONE);
            } else {
                llParent.setVisibility(View.GONE);
                tilNid.setVisibility(View.VISIBLE);
            }
        });

        RadioGroup rgOccupation = view.findViewById(R.id.rg_occupation);
        View tilCollege = view.findViewById(R.id.til_college);

        rgOccupation.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rb_student) {
                tilCollege.setVisibility(View.VISIBLE);
            } else {
                tilCollege.setVisibility(View.GONE);
            }
        });

        view.findViewById(R.id.btn_next_step1).setOnClickListener(v -> showStep2(inflater));
        view.findViewById(R.id.btn_back_walkin).setOnClickListener(v -> goBack());
    }

    private void showStep2(LayoutInflater inflater) {
        View view = inflater.inflate(R.layout.fragment_walkin_step2, wizardContainer, false);
        wizardContainer.removeAllViews();
        wizardContainer.addView(view);

        view.findViewById(R.id.btn_next_step2).setOnClickListener(v -> showStep3(inflater));
        view.findViewById(R.id.btn_prev_step2).setOnClickListener(v -> showStep1(inflater));
        view.findViewById(R.id.btn_back_step2).setOnClickListener(v -> goBack());
    }

    private void showStep3(LayoutInflater inflater) {
        View view = inflater.inflate(R.layout.fragment_walkin_step3, wizardContainer, false);
        wizardContainer.removeAllViews();
        wizardContainer.addView(view);

        view.findViewById(R.id.btn_complete_registration).setOnClickListener(v -> {
            Toast.makeText(getContext(), "Resident Registered Successfully!", Toast.LENGTH_LONG).show();
            goBack();
        });

        view.findViewById(R.id.btn_prev_step3).setOnClickListener(v -> showStep2(inflater));
        view.findViewById(R.id.btn_back_step3).setOnClickListener(v -> goBack());
    }

    private void goBack() {
        if (getParentFragmentManager().getBackStackEntryCount() > 0) {
            getParentFragmentManager().popBackStack();
        }
    }
}