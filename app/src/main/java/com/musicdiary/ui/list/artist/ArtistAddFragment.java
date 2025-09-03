package com.musicdiary.ui.list.artist;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputLayout;
import com.musicdiary.R;
import com.musicdiary.databinding.FragmentAddArtistBinding;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.artist.ArtistRepository;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.utils.Constants;
import com.musicdiary.utils.NetworkUtil;

import org.jetbrains.annotations.NonNls;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ArtistAddFragment extends Fragment {

    private List<Artist> artists;
    private ArtistViewModel artistViewModel;
    private boolean clickedInsertUpdate;
    private boolean isSearchPressed;
    private boolean isEdit;
    private FragmentAddArtistBinding binding;

    public ArtistAddFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(((AppCompatActivity) requireActivity()).getSupportActionBar()).setTitle(R.string.insert_artist_data);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAddArtistBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }


    @SuppressLint("ClickableViewAccessibility")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        isSearchPressed = false;
        isEdit = false;

        boolean isInsert = requireArguments().getBoolean("isInsert");

        ArtistRepository artistRepository =
                ServiceLocator.getInstance().getArtistRepository(requireActivity().getApplication());

        String currentUserId = ((User) Objects.requireNonNull(requireActivity()
                .getIntent().getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME))).getIdToken();

        artistViewModel = new ViewModelProvider(
                requireActivity(), new ArtistViewModelFactory(artistRepository, currentUserId))
                .get(ArtistViewModel.class);

        artists = new ArrayList<>();



        Button searchArtistButton = binding.buttonSearchArtist;
        Button addArtistButton = binding.buttonAddArtist;
        SwitchMaterial editArtistSwitch = binding.switchEditArtist;
        Button pickImageButton = binding.buttonPickImage;

        EditText artistNameEditText = binding.editTextSearchArtist;
        EditText artistGenreEditText = binding.editTextArtistGenre;
        EditText artistCountryEditText = binding.editTextArtistCountry;
        EditText artistMoodEditText = binding.editTextArtistMood;
        EditText artistBiographyEditText = binding.editTextArtistBiography;
        EditText imageURLEditText = binding.editTextImageURL;

        TextInputLayout artistGenreTextInputLayout  = binding.inputTextArtistGenre;
        TextInputLayout artistCountryTextInputLayout  = binding.inputTextArtistCountry;
        TextInputLayout artistMoodTextInputLayout  = binding.inputTextArtistMood;
        TextInputLayout artistBiographyTextInputLayout  = binding.inputTextArtistBiography;
        TextInputLayout imageURLTextInputLayout = binding.inputTextImageURL;

        List<EditText> editTextsEditable = new ArrayList<>();
        editTextsEditable.add(artistGenreEditText);
        editTextsEditable.add(artistCountryEditText);
        editTextsEditable.add(artistMoodEditText);
        editTextsEditable.add(artistBiographyEditText);
        editTextsEditable.add(imageURLEditText);


        List<TextInputLayout> textInputLayoutsEditable = new ArrayList<>();
        textInputLayoutsEditable.add(artistGenreTextInputLayout);
        textInputLayoutsEditable.add(artistCountryTextInputLayout);
        textInputLayoutsEditable.add(artistMoodTextInputLayout);
        textInputLayoutsEditable.add(artistBiographyTextInputLayout);
        textInputLayoutsEditable.add(imageURLTextInputLayout);


        artistBiographyTextInputLayout.setOnTouchListener((v, event) -> {
            v.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        });


        // UI change based on the operation type
        if (!isInsert){
            artistNameEditText.setEnabled(false);
            searchArtistButton.setVisibility(View.GONE);

            addArtistButton.setEnabled(false);
            pickImageButton.setEnabled(false);
            changeEditUI(false, editTextsEditable, textInputLayoutsEditable);
        }
        else {
            editArtistSwitch.setVisibility(View.GONE);
        }





        Artist currentArtist = requireArguments().getParcelable(Constants.CURRENT_ARTIST_EXTRA_NAME);
        if (currentArtist != null) {
            artistNameEditText.setText(currentArtist.getName());
            artistGenreEditText.setText(currentArtist.getGenre());
            artistCountryEditText.setText(currentArtist.getCountry());
            artistMoodEditText.setText(currentArtist.getMood());
            artistBiographyEditText.setText(currentArtist.getBiography());
            imageURLEditText.setText(currentArtist.getImageUrl());
        }

        MutableLiveData<Result> artistSearchMutableLiveData = artistViewModel.getArtistSearchMutableLiveData();
        artistSearchMutableLiveData.observe(getViewLifecycleOwner(),
            result -> {
                if (result.isSuccess()) {
                    if (isSearchPressed) {
                        this.artists.clear();
                        List <Artist> returnedArtists = ((Result.ArtistSuccess) result).getData().getArtists();

                        if (returnedArtists != null) {
                            this.artists.addAll(returnedArtists);
                        }

                        if (artists.isEmpty()){
                            Snackbar.make(view, R.string.no_artist_found,
                                    Snackbar.LENGTH_SHORT).show();
                        }
                        else{
                            Artist firstArtist = artists.get(0);
                            artistNameEditText.setText(firstArtist.getName());
                            artistGenreEditText.setText(firstArtist.getGenre());
                            artistCountryEditText.setText(firstArtist.getCountry());
                            artistMoodEditText.setText(firstArtist.getMood());
                            artistBiographyEditText.setText(firstArtist.getBiography());
                            imageURLEditText.setText(firstArtist.getImageUrl());
                        }
                    }
                } else {
                    Snackbar.make(view,
                            getString(R.string.error_retrieving_news),
                            Snackbar.LENGTH_SHORT).show();
                }
            }
        );

        MutableLiveData<Result> artistOperationsMutableLiveData = artistViewModel.getArtistOperationsMutableLiveData();
        artistOperationsMutableLiveData.observe(getViewLifecycleOwner(), result -> {
            if (clickedInsertUpdate)
                if (result.isSuccess()) {
                    Snackbar.make(view,
                            isInsert
                                    ? requireContext().getString(R.string.successful_insert)
                                    : requireContext().getString(R.string.successful_update),
                            Snackbar.LENGTH_SHORT).show();
                }
                else{
                    Snackbar.make(view,
                            ((Result.Error) result).getMessage(),
                            Snackbar.LENGTH_SHORT).show();
                }
        });

        searchArtistButton.setOnClickListener(v -> {
            isSearchPressed = true;
            String name = artistNameEditText.getText().toString().toLowerCase().trim();
            artistViewModel.searchArtists(name, NetworkUtil.isInternetAvailable(requireContext()));

        });

        if (isInsert) {
            addArtistButton.setText(R.string.add);
            addArtistButton.setOnClickListener(v -> {
                String idArtist = "";
                this.clickedInsertUpdate = true;
                if (!artists.isEmpty()) {
                    idArtist = artists.get(0).getIdArtist();
                }
                artistViewModel.insertArtist(new Artist(idArtist,
                                artistNameEditText.getText().toString(), "",
                                artistGenreEditText.getText().toString(),
                                artistMoodEditText.getText().toString(),
                                artistBiographyEditText.getText().toString(), "",
                                imageURLEditText.getText().toString(),
                                ((User) Objects.requireNonNull(requireActivity()
                                        .getIntent()
                                        .getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME)))
                                        .getIdToken()));
            });
        }
        else {
            addArtistButton.setText(R.string.update);
            addArtistButton.setOnClickListener(v -> {
                this.clickedInsertUpdate = true;
                Artist artistUpdated = new Artist("",
                        artistNameEditText.getText().toString(), "",
                        artistGenreEditText.getText().toString(),
                        artistMoodEditText.getText().toString(),
                        artistBiographyEditText.getText().toString(),
                        artistCountryEditText.getText().toString(),
                        imageURLEditText.getText().toString(),
                        ((User) Objects.requireNonNull(requireActivity()
                                .getIntent()
                                .getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME)))
                                .getIdToken());
                artistUpdated.setUid(Objects.requireNonNull(currentArtist).getUid());

                artistViewModel.updateArtist(artistUpdated);

            });
        }


        editArtistSwitch.setOnCheckedChangeListener((v, checked) -> {
            isEdit = !isEdit;
            addArtistButton.setEnabled(isEdit);
            pickImageButton.setEnabled(isEdit);
            changeEditUI(isEdit, editTextsEditable, textInputLayoutsEditable);
        });


        @NonNls
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("image/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        final ActivityResultLauncher<Intent> openDocumentLauncher =
                registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri uri = result.getData().getData();

                        requireContext().getContentResolver().takePersistableUriPermission(Objects.requireNonNull(uri), (Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION));
                        imageURLEditText.setText(uri.toString());

                    }
                });


        pickImageButton.setOnClickListener(v -> openDocumentLauncher.launch(intent));


    }

    private void changeEditUI(boolean isEdit, List<EditText> editTexts, List<TextInputLayout> textInputLayouts){
        for(int i = 0; i < editTexts.size(); i++) {
            EditText e = editTexts.get(i);
            TextInputLayout til = textInputLayouts.get(i);

            e.setFocusableInTouchMode(isEdit);
            e.setCursorVisible(isEdit);
            e.setClickable(isEdit);
            til.setBoxStrokeColorStateList((Objects.requireNonNull(ContextCompat.getColorStateList(requireContext(),
                    (isEdit) ? R.color.box_stroke_color_editable : R.color.box_stroke_color_readonly))));

        }
    }
}