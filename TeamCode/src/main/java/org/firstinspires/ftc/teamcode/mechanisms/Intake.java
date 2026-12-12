package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotor Intake;
    public void init(HardwareMap hwMap){
        Intake = hwMap.get(DcMotor.class, "INTAKE");

    }
    public void collect(boolean x){
        while(x){
    Intake.setPower(1.00);
}
    }
}
