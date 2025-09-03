package com.musicdiary.ui.user;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;
import com.musicdiary.R;
import com.musicdiary.databinding.FragmentProfileBinding;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.user.UserRepository;
import com.musicdiary.service.ServiceLocator;


public class ProfileFragment extends Fragment {

    private UserViewModel userViewModel;
    private FragmentProfileBinding binding;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        UserRepository userRepository = ServiceLocator.getInstance().getUserRepository(requireActivity().getApplication());
        userViewModel = new ViewModelProvider(requireActivity(), new UserViewModelFactory(userRepository)).get(UserViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        TextView userNameTextView = binding.textViewUserName;
        TextView userEmailTextView = binding.textViewUserEmail;


        MutableLiveData<Result> userMutableLiveData =
                userViewModel.getUserMutableLiveData();

        User currentUser = requireActivity().getIntent().getParcelableExtra("user");
        if (currentUser != null) {
            userNameTextView.setText(currentUser.getName());
            userEmailTextView.setText(currentUser.getEmail());
        }

        userMutableLiveData.observe(getViewLifecycleOwner(),
                result -> {
                    if (result.isSuccess()) {
                        User user = ((Result.UserSuccess) result).getData();
                        if (user == null ){
                            Intent intent = new Intent(getContext(), AccessActivity.class);
                            startActivity(intent);
                        }
                        else {
                            if (isVisible()) {
                                Snackbar.make(view,
                                        R.string.logout_error,
                                        Snackbar.LENGTH_SHORT).show();
                            }
                        }

                    } else {
                        if (isVisible()) {
                            Snackbar.make(view,
                                    ((Result.Error) result).getMessage(),
                                    Snackbar.LENGTH_SHORT).show();
                        }
                    }
                });


        Button buttonLogout = binding.buttonLogout;
        buttonLogout.setOnClickListener(v -> {
            if (currentUser != null && currentUser.getEmail().equalsIgnoreCase("guest")) {
                Intent intent = new Intent(getContext(), AccessActivity.class);
                startActivity(intent);
            }
            else{
                userViewModel.logout();
            }
        });
    }
}