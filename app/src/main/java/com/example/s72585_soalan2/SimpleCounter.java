package com.example.s72585_soalan2;

import static androidx.core.content.ContextCompat.getSystemService;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.animation.Animation;

class CompassActivity{
    SensorEventListener
    
    private lateinit int sensorManager;
// Arrays for sensor data
    private int lastAccelerometer = FloatArray(3);

    private int FloatArray(int i) {
        return 0;
    }

    private int lastMagnetometer = FloatArray(3);
    private boolean isAccelerometerSet = false;
    private boolean isMagnetometerSet = false;
    private int currentDegree = (int) 0f;

    public void onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compass)
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }
    public <event> void onSensorChanged(event: SensorEvent?) {
        if (event == null) return;
// Step 3: Capture data from both sensors
        if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(event.values, 0, lastAccelerometer, 0, event.values.size)
            isAccelerometerSet = true
        } else if (event.sensor.type == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(event.values, 0, lastMagnetometer, 0, event.values.size)
            isMagnetometerSet = true
        }
// Step 4: Calculate orientation if both sensors are ready
        if (isAccelerometerSet && isMagnetometerSet) {
            int rotationMatrix = FloatArray(9);
            int orientation = FloatArray(3);
            if (SensorManager.getRotationMatrix(rotationMatrix, null, lastAccelerometer, lastMagnetometer)) {
                SensorManager.getOrientation(rotationMatrix, orientation)
// orientation[0] is the Azimuth (rotation around Z-axis)
                int azimuthInRadians = orientation[0];
                int azimuthInDegrees = Math.toDegrees(azimuthInRadians.toDouble()).toFloat();
                updateCompass(azimuthInDegrees);
            }
        }
    }
    private void updateCompass(newDegree: Float) {
        int compassImage: ImageView = findViewById(R.id.compassImage);
        int degreeText: TextView = findViewById(R.id.degreeText);
// Smoothing animation (from last position to new position)
        int ra = RotateAnimation(
                -currentDegree,
                -newDegree,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        )
        ra.duration = 210;
        ra.fillAfter = true;
        compassImage.startAnimation(ra);
// Normalize to 0-360 for display
        int displayVal = (newDegree + 360) % 360;
        degreeText.text = "${displayVal.toInt()}°";
        currentDegree = newDegree;
    }
    public void onResume() ;{
        super.onResume();

        // Register Accelerometer and Magnetometer
        sensorManager.registerListener(this,
                sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER),
                SensorManager.SENSOR_DELAY_UI);
        sensorManager.registerListener(this,
                sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD),
                SensorManager.SENSOR_DELAY_UI);
    }
    override fun onPause() ;{
        super.onPause();
        sensorManager.unregisterListener(this);
    }
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
}
private class as {
}
