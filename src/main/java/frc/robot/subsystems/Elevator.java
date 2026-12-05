// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.


package frc.robot.subsystems;

import org.wpilib.command2.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.Constants;
import org.wpilib.hardware.motor.MotorController;



public class Elevator extends SubsystemBase {
    TalonFX m_elevator_motor; //Creates elevator motor object.

    public Elevator() {
        m_elevator_motor = new TalonFX(Constants.ElevatorConstants.ELEVATOR_ID, null);
    }


    public void setElevatorVolts(double volts){ //for testing
        m_elevator_motor.setVoltage(volts);
    }
    @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }

}

  
  