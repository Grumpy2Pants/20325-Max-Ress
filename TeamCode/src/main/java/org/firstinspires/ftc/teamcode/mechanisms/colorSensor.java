package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class colorSensor {

    NormalizedColorSensor colorsensor;
    private String colorSensorName = "color";

    public enum detectedColor{

        RED,

        BLUE,

        YELLOW,

        UNKNOWN

    }
    public void init(HardwareMap hardwareMap){
        colorsensor = hardwareMap.get(NormalizedColorSensor.class, colorSensorName);
        colorsensor.setGain(8);
    }

    public detectedColor getDetectedColor(Telemetry telemetry){
        NormalizedRGBA colors = colorsensor.getNormalizedColors();

        float normRed,normGreen, normBlue;
        normRed = colors.red / colors.alpha;
        normGreen = colors.green / colors.alpha;
        normBlue = colors.blue / colors.alpha;

        telemetry.addData("red",normRed);
        telemetry.addData("green", normGreen);
        telemetry.addData("blue", normBlue);

        //RED =
        //YELLOW =
        //BLUE =

        return detectedColor.UNKNOWN;


    }




}
