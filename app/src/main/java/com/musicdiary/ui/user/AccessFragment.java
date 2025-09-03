package com.musicdiary.ui.user;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.musicdiary.MusicDiary;
import com.musicdiary.R;
import com.musicdiary.databinding.FragmentAccessBinding;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.user.UserRepository;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.ui.MainActivity;
import com.musicdiary.utils.Constants;

import org.jetbrains.annotations.NonNls;

import java.util.Objects;
import java.util.regex.Pattern;


public class AccessFragment extends Fragment {

    private TextInputLayout emailTextInputLayout;
    private TextInputLayout passwordTextInputLayout;
    private UserViewModel userViewModel;
    private FragmentAccessBinding binding;


    public AccessFragment() {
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
        binding = FragmentAccessBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        emailTextInputLayout = binding.textInputLayoutEmail;
        passwordTextInputLayout = binding.textInputLayoutPassword;

        Button loginButton = binding.buttonLoginConfirm;
        Button guestButton = binding.buttonLoginGuest;
        Button registerButton = binding.buttonRegister;


        MutableLiveData<Result> userMutableLiveData =
                userViewModel.getUserMutableLiveData();


        userMutableLiveData.observe(
                getViewLifecycleOwner(), result -> {
                    if (result.isSuccess()) {
                        User user = ((Result.UserSuccess) result).getData();
                        if (user != null) {
                            Intent intent = new Intent(getContext(), MainActivity.class);
                            intent.putExtra(Constants.CURRENT_USER_EXTRA_NAME, user);
                            startActivity(intent);
                        }
                    } else {
                        Snackbar.make(view,
                                ((Result.Error) result).getMessage(),
                                Snackbar.LENGTH_SHORT).show();
                    }
                });

        loginButton.setOnClickListener(v -> {

            String email = Objects.requireNonNull(Objects.requireNonNull(emailTextInputLayout.getEditText())).getText().toString();
            String psw = Objects.requireNonNull(passwordTextInputLayout.getEditText()).getText().toString();

            if (isEmailValid(email) & isPasswordValid(psw)) {
                //binding.progressBar.setVisibility(View.VISIBLE);

                userViewModel.getUser(email, psw, true);
                //binding.progressBar.setVisibility(View.GONE);
            } else {
                Snackbar.make(requireActivity().findViewById(android.R.id.content),
                        R.string.error_email_login, Snackbar.LENGTH_SHORT).show();
            }

        });

        // Check for already logged in user only once per application launch
        MusicDiary musicDiaryApp = ((MusicDiary) requireActivity().getApplication());
        boolean loggedUserChecked = musicDiaryApp.getLoggedUserChecked();

        if (!loggedUserChecked) {
            musicDiaryApp.setLoggedUserChecked(true);
            userViewModel.getLoggedUser();
        }


        guestButton.setOnClickListener(v -> userViewModel.getGuest());

        registerButton.setOnClickListener(v -> Navigation.findNavController(v).navigate(R.id.action_accessFragment_to_registerFragment));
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
        @NonNls Pattern PASSWORD_PATTERN = Pattern.compile("[a-zA-Z0-9!@#$]{8,24}");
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