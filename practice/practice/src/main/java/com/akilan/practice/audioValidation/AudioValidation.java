package com.akilan.practice.audioValidation;

import be.tarsos.dsp.AudioDispatcher;
import be.tarsos.dsp.AudioEvent;
import be.tarsos.dsp.AudioProcessor;
import be.tarsos.dsp.io.jvm.AudioDispatcherFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/audio")
public class AudioValidation {

    @GetMapping("/has-sound")
    public ResponseEntity<Boolean> hasSound() throws Exception {

        String file = "C:\\Users\\aximsoft\\Downloads\\practice\\" +
                "practice\\src\\main\\java\\com\\akilan\\practice\\ImageResponseAPI\\Controller\\Recording_2.m4a";

        final double threshold = 0.02;  // amplitude range is -1 to +1

        final Boolean[] soundDetected = {false};

        AudioDispatcher dispatcher = AudioDispatcherFactory.fromPipe(file, 44100, 1024, 0);

        dispatcher.addAudioProcessor(new AudioProcessor() {

            @Override
            public boolean process(AudioEvent event) {
                float[] buffer = event.getFloatBuffer();
                for (float sample : buffer) {

                    if (Math.abs(sample) > threshold) {
                        soundDetected[0] = true;
                        return false; // stop processing early
                    }
                }
                return true;
            }
            @Override public void processingFinished() {}
        });
        dispatcher.run();
        return ResponseEntity.ok( soundDetected[0]);
    }
}
