package com.jamielewis.podcasthub;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    TextView tvEpisodeAndHost;
    Button playButton;
    MediaPlayer playMedia;
    int episode = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String[] titles = {"Episode 1: Lilo and Stitch", "Episode 2: Somewhere over the rainbow", "Episode 3: Thateka"};
        String[] hosts = {"Host: Lilo", "Host: Isreal", "Host: Drizzy Sam"};
        int[] audioFiles = {R.raw.episode1, R.raw.episode2, R.raw.episode3};

        listView = findViewById(R.id.lvPodcastEpisodes);
        tvEpisodeAndHost = findViewById(R.id.textView3);
        playButton = findViewById(R.id.buttonPlayPause);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, titles);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            tvEpisodeAndHost.setText(titles[position] + "\n" + hosts[position]);
            episode = position;

            if (playMedia != null) {
                playMedia.release();
                playMedia = null;
            }


            playMedia = MediaPlayer.create(this, audioFiles[position]);


            playButton.setText("Play");
        });

        playButton.setOnClickListener(v -> {
            if (episode == -1) {
                tvEpisodeAndHost.setText("Please select an episode first.");
                return;
            }

            if (playMedia != null) {
                if (playMedia.isPlaying()) {
                    playMedia.pause();
                    playButton.setText("Play");
                } else {
                    playMedia.start();
                    playButton.setText("Pause");
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (playMedia != null) {
            playMedia.release();
            playMedia = null;
        }
    }
}
