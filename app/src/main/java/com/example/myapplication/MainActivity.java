package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;

// If you are using CircleImageView from the library:
// import de.hdodenhof.circleimageview.CircleImageView;

public class MainActivity extends AppCompatActivity {

    // Declare UI elements
    // private CircleImageView profileImage; // Use this if you are using CircleImageView
    private ImageView profileImage; // Use this if you are using a regular ImageView
    private TextView userNameLabel;
    private EditText searchBar;
    private ImageView saveLifeIllustration;

    // Assuming IDs for the clickable cards based on your screenshot
    private View bloodDonorCard; // Example for a clickable layout like CardView or LinearLayout
    private View bloodRecipientCard;
    private View createPostCard;
    private View bloodGivenCard;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // This line connects your Java code to the XML layout

        // Initialize UI elements by finding them by their IDs
        // If using CircleImageView:
        // profileImage = findViewById(R.id.profile_image);
        profileImage = findViewById(R.id.profile_image); // For regular ImageView
        userNameLabel = findViewById(R.id.user_name_label);
        searchBar = findViewById(R.id.search_bar);
        saveLifeIllustration = findViewById(R.id.save_life_illustration);

        // Initialize card views
        bloodDonorCard = findViewById(R.id.blood_donor_card); // Make sure these IDs exist in your XML
        bloodRecipientCard = findViewById(R.id.blood_recipient_card);
        createPostCard = findViewById(R.id.create_post_card);
        bloodGivenCard = findViewById(R.id.blood_given_card);

        // Example: Set initial text for the username
        userNameLabel.setText("User name"); // You can replace this with dynamic data

        // Example: Set a click listener for the profile image
        profileImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Profile Image Clicked!", Toast.LENGTH_SHORT).show();
                // Add code here to open profile settings, etc.
            }
        });

        // Example: Set click listeners for the cards
        if (bloodDonorCard != null) {
            bloodDonorCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "Blood Donor Card Clicked!", Toast.LENGTH_SHORT).show();
                    // Intent to start BloodDonorActivity, for example
                }
            });
        }

        if (bloodRecipientCard != null) {
            bloodRecipientCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "Blood Recipient Card Clicked!", Toast.LENGTH_SHORT).show();
                    // Intent to start BloodRecipientActivity, for example
                }
            });
        }

        if (createPostCard != null) {
            createPostCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "Create Post Card Clicked!", Toast.LENGTH_SHORT).show();
                    // Intent to start CreatePostActivity, for example
                }
            });
        }

        if (bloodGivenCard != null) {
            bloodGivenCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "Blood Given Card Clicked!", Toast.LENGTH_SHORT).show();
                    // Intent to show blood donation history, for example
                }
            });
        }

        // You might also want to set up text change listeners for the search bar, etc.
    }
}