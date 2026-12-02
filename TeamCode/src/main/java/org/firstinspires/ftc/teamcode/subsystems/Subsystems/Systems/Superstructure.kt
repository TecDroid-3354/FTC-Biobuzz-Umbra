package org.firstinspires.ftc.teamcode.subsystems.Subsystems.Systems

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.IMU
import com.qualcomm.robotcore.hardware.ImuOrientationOnRobot
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SequentialCommandGroup
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import com.seattlesolvers.solverslib.geometry.Pose2d
import com.seattlesolvers.solverslib.hardware.motors.MotorEx
import org.firstinspires.ftc.ftccommon.internal.manualcontrol.parameters.ImuParameters
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.Catapult.Catapult
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.Catapult.CatapultConstants
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.Chasis.TankDrive
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.Intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.Intake.IntakeConstants
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.IntakePatita.IntakePatita
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.IntakePatita.IntakePatitaConstants
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.ShooterRoller.ShooterRoller
import org.firstinspires.ftc.teamcode.utils.Angle
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.devices.OpServoEx
import org.firstinspires.ftc.teamcode.utils.extensions.a
import org.firstinspires.ftc.teamcode.utils.extensions.b
import org.firstinspires.ftc.teamcode.utils.extensions.onFalse
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue

class Superstructure (val hardwareMap: HardwareMap,val startingpose: Pose2d) {

    lateinit var catapult: Catapult
    lateinit var intakePatita: IntakePatita
    lateinit var intake: Intake
    lateinit var chasis: TankDrive
    lateinit var imu: IMU

    lateinit var tank: TankDrive

    init {

        catapult =   Catapult(hardwareMap)
        intakePatita = IntakePatita(hardwareMap)
        intake = Intake(hardwareMap)
<<<<<<< HEAD
        tank = TankDrive (hardwareMap, )
=======
        imu = hardwareMap.get(IMU::class.java, "imu")
        val revHubOrientationOnRobot = RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
            RevHubOrientationOnRobot.UsbFacingDirection.UP
        )
        imu.initialize(IMU.Parameters(revHubOrientationOnRobot))
        imu.resetYaw()
        chasis = TankDrive(hardwareMap, { getAngle() }, startingpose)
    }

    fun getAngle(): Angle {
        return Angle.fromDegrees(AngleUnit.normalizeDegrees(imu.robotYawPitchRollAngles.getYaw(
            AngleUnit.DEGREES)))
>>>>>>> 35079e093ceb6c94e34bfd616d70ddc15231b477
    }

    fun enableintakeCMD(): Command {
        return InstantCommand({ intake.enableintake() })
    }
    fun disableintakeCMD(): Command {
        return InstantCommand({ intake.disableintake() })

    }
    fun raisePatitaCMD(): Command {
        return InstantCommand({ intakePatita.IntakeDeployAngle(IntakePatitaConstants.Mechanical.DEPLOY_ANGLE) })
    }

    fun closePatitaCMD(): Command {
        return InstantCommand({ intakePatita.IntakeDeployAngle(IntakePatitaConstants.Mechanical.UNLOADED_ANGLE) })
    }

    fun intakePollenSequence(): SequentialCommandGroup {
        return SequentialCommandGroup(
            raisePatitaCMD(),
            enableintakeCMD()
        )
    }
    fun stopIntakePollenSequence(): SequentialCommandGroup {
        return SequentialCommandGroup(closePatitaCMD(), disableintakeCMD())
    }
    fun setVelocity(velocity: AngularVelocity){
    }
    fun enableCatapultCMD() : Command {
        return InstantCommand({ catapult.setVelocity(AngularVelocity.fromRps(33.0))})
    }
    fun disableCatapultCMD() : Command {
        return InstantCommand({ catapult.setVelocity(AngularVelocity.fromRps(0.0))})
    }
    fun shootSequence (): SequentialCommandGroup{
        return SequentialCommandGroup(enableintakeCMD(),enableCatapultCMD())
    }
    fun stopShootSequence(): SequentialCommandGroup{
        return SequentialCommandGroup(disableintakeCMD(),disableCatapultCMD())
    }

}






