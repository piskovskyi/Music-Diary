package com.musicdiary.ui.list.album;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputLayout;
import com.musicdiary.R;
import com.musicdiary.databinding.FragmentAddAlbumBinding;
import com.musicdiary.model.album.Album;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.album.AlbumRepository;
import com.musicdiary.repository.artist.ArtistRepository;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.ui.list.artist.ArtistViewModel;
import com.musicdiary.ui.list.artist.ArtistViewModelFactory;
import com.musicdiary.utils.Constants;

import org.jetbrains.annotations.NonNls;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AlbumAddFragment extends Fragment {

    private AlbumViewModel albumViewModel;
    private ArtistViewModel artistViewModel;
    private SpinnerAdapter adapterArtists;
    private Spinner spinnerAlbumArtist;
    private List<Artist> artists;
    private Artist currentArtist;
    private boolean clickedInsertUpdate;
    private boolean isEdit;
    private FragmentAddAlbumBinding binding;


    public AlbumAddFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(((AppCompatActivity) requireActivity())
                .getSupportActionBar()).setTitle(R.string.insert_album_data);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAddAlbumBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @SuppressLint("ClickableViewAccessibility")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        isEdit = false;

        artists = new ArrayList<>();

        boolean isInsert = requireArguments().getBoolean("isInsert");
        this.clickedInsertUpdate = false;


        SwitchMaterial editAlbumSwitch = binding.switchEditAlbum;
        Button addAlbumButton = binding.buttonAddAlbum;
        Button pickImageButton = binding.buttonPickImage;
        spinnerAlbumArtist = binding.spinnerAlbumArtist;


        EditText albumNameEditText = binding.editTextNameAlbum;
        EditText albumGenreEditText = binding.editTextAlbumGenre;
        EditText albumMoodEditText = binding.editTextAlbumMood;
        EditText albumDescriptionEditText = binding.editTextAlbumDescription;
        EditText imageUrlEditText = binding.editTextImageURL;

        TextInputLayout albumNameTextInputLayout = binding.inputTextNameAlbum;
        TextInputLayout albumGenreTextInputLayout = binding.inputTextAlbumGenre;
        TextInputLayout albumMoodTextInputLayout = binding.inputTextAlbumMood;
        TextInputLayout albumDescriptionTextInputLayout = binding.inputTextAlbumDescription;
        TextInputLayout imageUrlTextInputLayout = binding.inputTextImageURL;


        List<EditText> editTextsEditable = new ArrayList<>();
        editTextsEditable.add(albumNameEditText);
        editTextsEditable.add(albumGenreEditText);
        editTextsEditable.add(albumMoodEditText);
        editTextsEditable.add(albumDescriptionEditText);
        editTextsEditable.add(imageUrlEditText);


        List<TextInputLayout> textInputLayoutsEditable = new ArrayList<>();
        textInputLayoutsEditable.add(albumNameTextInputLayout);
        textInputLayoutsEditable.add(albumGenreTextInputLayout);
        textInputLayoutsEditable.add(albumMoodTextInputLayout);
        textInputLayoutsEditable.add(albumDescriptionTextInputLayout);
        textInputLayoutsEditable.add(imageUrlTextInputLayout);


        albumDescriptionEditText.setOnTouchListener((v, event) -> {
            v.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        });


        // UI change based on the operation type
        if (!isInsert){
            albumNameEditText.setEnabled(false);

            addAlbumButton.setEnabled(false);
            pickImageButton.setEnabled(false);
            changeEditUI(false, editTextsEditable, textInputLayoutsEditable);
        }



        spinnerAlbumArtist.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i < artists.size()) {
                    currentArtist = artists.get(i);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });




        AlbumRepository albumRepository =
                ServiceLocator.getInstance().getAlbumRepository(requireActivity().getApplication());

        ArtistRepository artistRepository =
                ServiceLocator.getInstance().getArtistRepository(requireActivity().getApplication());

        String currentUserId = ((User) Objects.requireNonNull(requireActivity()
                .getIntent().getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME))).getIdToken();


        artistViewModel = new ViewModelProvider(
                requireActivity(), new ArtistViewModelFactory(artistRepository, currentUserId))
                .get(ArtistViewModel.class);
        adapterArtists = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, artists);

        MutableLiveData<Result> artistMutableLiveData = artistViewModel.getArtistAllMutableLiveData();
        artistMutableLiveData.observe(getViewLifecycleOwner(),
                result -> {
                    if (result.isSuccess()) {
                        this.artists.clear();
                        this.artists.addAll(((Result.ArtistSuccess) result).getData().getArtists());
                        List<String> artistNames = new ArrayList<>();
                        artists.forEach(a -> artistNames.add(a.getName()));
                        adapterArtists = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, artistNames);
                        spinnerAlbumArtist.setAdapter(adapterArtists);

                        spinnerAlbumArtist.setSelection(artists.indexOf(artistViewModel.getSelectedArtist()));

                    } else {
                        Snackbar.make(view,
                                ((Result.Error) result).getMessage(),
                                Snackbar.LENGTH_SHORT).show();
                    }
                });

        artistViewModel.getAllArtists("");



        albumViewModel = new ViewModelProvider(
                requireActivity(), new AlbumViewModelFactory(albumRepository, currentUserId))
                .get(AlbumViewModel.class);

        MutableLiveData<Result> albumOperationsMutableLiveData = albumViewModel.getAlbumOperationsMutableLiveData();
        albumOperationsMutableLiveData.observe(getViewLifecycleOwner(), result -> {
            if (clickedInsertUpdate) {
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
            }
        });


        Album currentAlbum = requireArguments().getParcelable(Constants.CURRENT_ALBUM_EXTRA_NAME);
        if (currentAlbum != null) {
            albumNameEditText.setText(currentAlbum.getName());
            albumGenreEditText.setText(currentAlbum.getGenre());
            albumMoodEditText.setText(currentAlbum.getMood());
            albumDescriptionEditText.setText(currentAlbum.getDescription());
            imageUrlEditText.setText(currentAlbum.getImageUrl());
        }


        if (isInsert) {

            addAlbumButton.setText(R.string.add);
            addAlbumButton.setOnClickListener(v -> {
                this.clickedInsertUpdate = true;
                albumViewModel.insertAlbum(new Album(currentArtist.getUid(), "", currentArtist.getIdArtist(),
                        albumNameEditText.getText().toString(), currentArtist.getName(),
                        "", "", albumGenreEditText.getText().toString(),
                        albumMoodEditText.getText().toString(),
                        albumDescriptionEditText.getText().toString(),
                        imageUrlEditText.getText().toString(),
                        ((User) Objects.requireNonNull(requireActivity()
                                .getIntent().getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME))).getIdToken(), true));

                //Navigation.findNavController(view).navigate(R.id.action_addAlbumFragment_to_listFragment);
            });
        }
        else {
            addAlbumButton.setText(R.string.update);
            addAlbumButton.setOnClickListener(v -> {
                this.clickedInsertUpdate = true;
                Album albumUpdated = new Album(
                        currentArtist.getUid(),
                        "",
                        currentArtist.getIdArtist(),
                        albumNameEditText.getText().toString(),
                        currentArtist.getName(),
                        "", "",
                        albumGenreEditText.getText().toString(),
                        albumMoodEditText.getText().toString(),
                        albumDescriptionEditText.getText().toString(),
                        imageUrlEditText.getText().toString(),
                        ((User) Objects.requireNonNull(requireActivity()
                                .getIntent()
                                .getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME)))
                                .getIdToken(), true);
                albumUpdated.setUid(Objects.requireNonNull(currentAlbum).getUid());


                albumViewModel.updateAlbum(albumUpdated);
                //Navigation.findNavController(view).navigate(R.id.action_addAlbumFragment_to_listFragment);
            });
        }


        editAlbumSwitch.setOnCheckedChangeListener((v, checked) -> {
            isEdit = !isEdit;
            addAlbumButton.setEnabled(isEdit);
            pickImageButton.setEnabled(isEdit);
            changeEditUI(isEdit, editTextsEditable, textInputLayoutsEditable);
        });






        @NonNls Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("image/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        final ActivityResultLauncher<Intent> openDocumentLauncher =
                registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri uri = result.getData().getData();

                        requireContext().getContentResolver().takePersistableUriPermission(Objects.requireNonNull(uri), (Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION));
                        imageUrlEditText.setText(uri.toString());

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
        spinnerAlbumArtist.setEnabled(isEdit);
    }
}