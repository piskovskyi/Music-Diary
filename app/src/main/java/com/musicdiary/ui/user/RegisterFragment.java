package com.musicdiary.ui.user;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.musicdiary.R;
import com.musicdiary.databinding.FragmentRegisterBinding;
import com.musicdiary.model.Result;
import com.musicdiary.repository.user.UserRepository;
import com.musicdiary.service.ServiceLocator;

import java.util.Objects;
import java.util.regex.Pattern;


public class RegisterFragment extends Fragment {

    private TextInputLayout emailTextInputLayout;
    private TextInputLayout passwordTextInputLayout;
    private UserViewModel userViewModel;
    private FragmentRegisterBinding binding;


    public RegisterFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        UserRepository userRepository = ServiceLocator.getInstance()
                .getUserRepository(requireActivity().getApplication());
        userViewModel = new ViewModelProvider(requireActivity(),
                new UserViewModelFactory(userRepository)).get(UserViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        emailTextInputLayout = binding.textInputLayoutEmail;
        passwordTextInputLayout = binding.textInputLayoutPassword;
        Button registerButton = binding.buttonRegisterConfirm;


        MutableLiveData<Result> userMutableLiveData =
                userViewModel.getUserMutableLiveData();


        userMutableLiveData.observe(
                getViewLifecycleOwner(), result -> {
                    if (result.isSuccess()) {
                        Snackbar.make(view, R.string.signed_up_successfully,
                                Snackbar.LENGTH_SHORT).show();
                        Navigation.findNavController(view).navigate(
                                R.id.action_registerFragment_to_accessFragment);
                    } else {
                        Snackbar.make(view,// requireActivity().findViewById(android.R.id.content),
                                ((Result.Error) result).getMessage(),
                                Snackbar.LENGTH_SHORT).show();
                    }
                });


        registerButton.setOnClickListener(v -> {

            String email = Objects.requireNonNull(emailTextInputLayout.getEditText()).getText().toString();
            String psw = Objects.requireNonNull(passwordTextInputLayout.getEditText()).getText().toString();

            if (isEmailValid(email) & isPasswordValid(psw)) {
                userViewModel.getUser(email, psw, false);
            } else {
                Snackbar.make(requireActivity().findViewById(android.R.id.content),
                        R.string.error_email_login, Snackbar.LENGTH_SHORT).show();
            }
        });
    }


    private boolean isEmailValid(String email) {
        boolean result = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();

        if (result) {
            Objects.requireNonNull(emailTextInputLayout.getEditText()).setError(null);
        }
        else{
            Objects.requireNonNull(emailTextInputLayout.getEditText()).setError(getString(R.string.wrong_email));
        }

        return result;
    }

    private boolean isPasswordValid(String psw) {
        Pattern PASSWORD_PATTERN = Pattern.compile("[a-zA-Z0-9!@#$]{8,24}");
        boolean result =  psw.length() >= 8 && PASSWORD_PATTERN.matcher(psw).matches();

        if (result) {
            Objects.requireNonNull(passwordTextInputLayout.getEditText()).setError(null);
        }
        else{
            Objects.requireNonNull(passwordTextInputLayout.getEditText()).setError(getString(R.string.wrong_password));
        }

        return result;
    }

}