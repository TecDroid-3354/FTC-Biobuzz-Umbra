package org.firstinspires.ftc.teamcode.subsystems.Subsystems.Intake

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.hardware.motors.MotorEx
import com.seattlesolvers.solverslib.hardware.servos.ServoEx

class Intake(val hardwareMap: HardwareMap) {
    private val servointake1: ServoEx
    private val servointake2: ServoEx
    private val servoindexer1: ServoEx
    private val servoindexer2: ServoEx


    init {
        servointake1 = ServoEx(hardwareMap, IntakeConstants.Identification.intakeMotorID)
        servointake1.setInverted(IntakeConstants.Configuration.isServoIntake1Inverted)

        servointake2 = ServoEx(hardwareMap, IntakeConstants.Identification.intakeMotorID1)
       servointake2.setInverted(IntakeConstants.Configuration.isServoIntake2Inverted)

        servoindexer1 = ServoEx(hardwareMap, IntakeConstants.Identification.indexerMotorID)
        servoindexer1.setInverted(IntakeConstants.Configuration.isServoIndexer1Inverted)

        servoindexer2 = ServoEx(hardwareMap, IntakeConstants.Identification.indexerMotorID2)
        servoindexer2.setInverted(IntakeConstants.Configuration.isServoIndexer2Inverted)

    }
    fun enableintake(){
        servointake1.set(1.0)
        servointake2.set(1.0)
    }
    fun enableindexer(){
        servoindexer1.set(1.0)
        servoindexer2.set(1.0)
    }
    fun disableindexer(){
        servoindexer1.set(0.0)
        servoindexer2.set(0.0)
    }
    fun disableintake(){
        servointake1.set(0.0)
        servointake2.set(0.0)
    }

}


