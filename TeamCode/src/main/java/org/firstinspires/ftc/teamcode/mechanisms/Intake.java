
package org.firstinspires.ftc.teamcode.mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    private DcMotor intake;

    public void init(HardwareMap hwMap) {
        intake = hwMap.get(DcMotor.class, "INTAKE");
    }

    public void collect(boolean x) {
        if (x) {
            intake.setPower(-1.0);
        } else {
            intake.setPower(0.0);
        }
    }

    public Command collect1(boolean x) {
        return instant(() -> {
            if (x) {
                intake.setPower(-1.0);
            } else {
                intake.setPower(0.0);
            }
        });
    }
}
