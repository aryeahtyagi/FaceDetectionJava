package org.example;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_objdetect.CascadeClassifier;
import org.bytedeco.opencv.opencv_videoio.VideoCapture;
import org.bytedeco.opencv.opencv_face.LBPHFaceRecognizer;

import static org.bytedeco.opencv.global.opencv_core.CV_32SC1;
import static org.bytedeco.opencv.global.opencv_imgproc.*;
import static org.bytedeco.opencv.global.opencv_imgcodecs.*;

import java.io.File;

public class FaceTrainer {

    public static void main(String[] args) {
        // Load Haar Cascade for face detection
        String cascadePath = "src/main/resources/haarcascade_frontalface_default.xml";
        System.out.println("path:"+cascadePath);
        CascadeClassifier faceCascade = new CascadeClassifier(cascadePath);
        if (faceCascade.empty()) {
            System.err.println("Error: Cannot load face cascade.");
            return;
        }

        VideoCapture camera = new VideoCapture(0); // open default webcam
        if (!camera.isOpened()) {
            System.err.println("Error: Cannot open webcam.");
            return;
        }

        int samples = 0;
        int totalSamples = 150; // number of images to collect
        String datasetPath = "dataset/";
        new File(datasetPath).mkdirs();

        Mat frame = new Mat();
        Mat gray = new Mat();

        System.out.println("Starting face capture. Look at the camera...");

        while (samples < totalSamples) {
            if (!camera.read(frame) || frame.empty()) {
                continue;
            }

            cvtColor(frame, gray, COLOR_BGR2GRAY);

            RectVector faces = new RectVector();
            faceCascade.detectMultiScale(gray, faces);

            for (int i = 0; i < faces.size(); i++) {
                Rect face = faces.get(i);

                // Crop face
                Mat faceROI = new Mat(gray, face);
                resize(faceROI, faceROI, new Size(200, 200));

                String filename = datasetPath + "user." + samples + ".jpg";
                imwrite(filename, faceROI);
                samples++;

                rectangle(frame, face, new Scalar(0, 255, 0, 2), 2, 8, 0);

                System.out.println("Captured image " + samples + "/" + totalSamples);

                if (samples >= totalSamples) break;
            }
        }

        camera.release();
        System.out.println("Finished capturing. Now training...");

        // Load all captured images for training
        File[] files = new File(datasetPath).listFiles();
        if (files == null) {
            System.err.println("No images found!");
            return;
        }

        MatVector images = new MatVector(files.length);
        Mat labels = new Mat(files.length, 1, CV_32SC1);
        int counter = 0;

        for (File f : files) {
            Mat img = imread(f.getAbsolutePath(), IMREAD_GRAYSCALE);
            images.put(counter, img);
            labels.ptr(counter).putInt(1); // Label "1" for you
            counter++;
        }

        LBPHFaceRecognizer recognizer = LBPHFaceRecognizer.create();
        recognizer.train(images, labels);
        recognizer.save("face-model.xml");

        System.out.println("Training complete. Model saved as face-model.xml");
    }
}
