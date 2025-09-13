# Face Recognition Java Project

A Java-based face recognition system that uses OpenCV (via JavaCV/Bytedeco) to train a user's face and later detect and authorize access based on the trained model.

---

## Project Overview

This project consists of **two main Java classes**:

1. **FaceTrainer.java**
    - Captures images from the webcam to create a dataset of the user's face.
    - Trains an LBPH (Local Binary Patterns Histogram) face recognizer using the captured images.
    - Saves the trained model as `face-model.xml`.

2. **FaceDetector.java**
    - Uses the webcam to capture an image.
    - Detects faces using Haar Cascade classifier.
    - Uses the previously trained LBPH model to recognize if the face matches the trained user.
    - Prints `Welcome King` if authorized, `Unauthorized` otherwise.

---

## Features

- Capture multiple images from webcam for training.
- Train an LBPH face recognizer model.
- Detect faces and recognize the trained user.
- Works with any webcam.
- Console output for authorization results.

---

## Requirements

- Java 17 or higher
- Gradle or Maven for building the project
- Webcam available on your system
- JavaCV / OpenCV dependencies (via Bytedeco)

Dependencies (Gradle example):

```gradle
dependencies {
    implementation 'org.bytedeco:javacv:1.5.8'
    implementation 'org.bytedeco:opencv:4.9.0-1.5.8'
    implementation 'com.github.sarxos:webcam-capture:0.3.12'
}
```

---

## Project Structure

```
FaceRecognitionProject/
├── src/main/java/org/example/
│   ├── FaceTrainer.java      # Captures and trains user face images
│   └── FaceDetector.java     # Detects and authorizes face
├── src/main/resources/
│   └── haarcascade_frontalface_default.xml
├── dataset/                  # Captured training images
├── face-model.xml            # Saved LBPH trained model
├── build.gradle
└── README.md
```

---

## How to Use

### 1. Train the Model

Run the `FaceTrainer` class to capture images and train the model:

```bash
gradle run --args='org.example.FaceTrainer'
```

- This opens the webcam.
- Captures 150 images of your face.
- Saves the dataset in `dataset/`.
- Trains LBPH model and saves `face-model.xml`.

### 2. Detect and Authorize

Run the `FaceDetector` class to check if the user is authorized:

```bash
gradle run --args='org.example.FaceDetector'
```

- Waits 3 seconds before taking a snapshot.
- Detects face and predicts using trained model.
- Console prints:
  - `Welcome King` → if recognized.
  - `Unauthorized` → if face does not match.
  - `No Face Detected` → if no face is captured.

---

## Notes

- Ensure your Haar Cascade XML file (`haarcascade_frontalface_default.xml`) is in `src/main/resources/`.
- If you want to ignore the `dataset/` folder in Git, add to `.gitignore`:

```
dataset/
```

- LBPH threshold is currently set to `60.0` confidence.
- Webcam must be accessible by Java.

---

## License

MIT License. Free to use, modify, and distribute.