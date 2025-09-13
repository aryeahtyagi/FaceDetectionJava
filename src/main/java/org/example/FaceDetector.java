package org.example;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamResolution;
import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.opencv_face.LBPHFaceRecognizer;
import org.bytedeco.opencv.opencv_objdetect.CascadeClassifier;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

import static org.bytedeco.opencv.global.opencv_core.CV_8UC3;
import static org.bytedeco.opencv.global.opencv_imgproc.*;

public class FaceDetector {

    // BufferedImage -> Mat
    public static Mat bufferedImageToMat(BufferedImage bi) {
        Mat mat = new Mat(bi.getHeight(), bi.getWidth(), CV_8UC3);
        byte[] data = ((DataBufferByte) bi.getRaster().getDataBuffer()).getData();
        mat.data().put(data);
        return mat;
    }

    public static void main(String[] args) throws InterruptedException {
        // Load Haar Cascade
        String cascadePath = "src/main/resources/haarcascade_frontalface_default.xml";
        CascadeClassifier faceCascade = new CascadeClassifier(cascadePath);
        if (faceCascade.empty()) {
            System.err.println("Error: Cannot load face cascade!");
            return;
        }

        // Load LBPH Model
        LBPHFaceRecognizer recognizer = LBPHFaceRecognizer.create();
        recognizer.read("face-model.xml");

        // Open webcam
        Webcam webcam = Webcam.getDefault();
        if (webcam == null) {
            System.out.println("No webcam detected!");
            return;
        }
        Dimension size = WebcamResolution.VGA.getSize();
        webcam.setViewSize(size);
        webcam.open();

        System.out.println("Waiting 3 seconds before checking...");
        Thread.sleep(3000);

        // Capture a frame
        BufferedImage image = webcam.getImage();
        if (image == null) {
            System.out.println("Failed to capture image.");
            webcam.close();
            return;
        }

        Mat matImage = bufferedImageToMat(image);
        Mat gray = new Mat();
        cvtColor(matImage, gray, COLOR_BGR2GRAY);

        // Detect faces
        RectVector faces = new RectVector();
        faceCascade.detectMultiScale(gray, faces);

        String resultText;
        if (faces.size() > 0) {
            Rect face = faces.get(0);
            Mat faceROI = new Mat(gray, face);
            resize(faceROI, faceROI, new Size(200, 200));

            int[] labelArr = new int[1];
            double[] confidence = new double[1];
            recognizer.predict(faceROI, labelArr, confidence);

            if (labelArr[0] == 1 && confidence[0] < 60.0) {
                resultText = "Welcome King";
            } else {
                resultText = "Unauthorized";
            }
        } else {
            resultText = "No Face Detected";
        }

        // Print result
        System.out.println(resultText);

        // Cleanup
        webcam.close();
    }
}
