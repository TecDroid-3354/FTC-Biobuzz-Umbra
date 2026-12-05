package org.firstinspires.ftc.teamcode.subsystems.Subsystems.Catapult


import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.RunCommand
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.command.button.Trigger
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import com.seattlesolvers.solverslib.hardware.motors.MotorEx
import org.firstinspires.ftc.teamcode.utils.AngularVelocity
import org.firstinspires.ftc.teamcode.utils.extensions.rightTrigger


class Catapult(hardwareMap: HardwareMap): SubsystemBase() {

    private val rightMotorCatapult: MotorEx
    private val leftMotorCatapult: MotorEx


    init {
        leftMotorCatapult=  MotorEx(hardwareMap, CatapultConstants.Identification.leftMotorID)
        leftMotorCatapult.setInverted(CatapultConstants.Configuration.leftInverted)
        leftMotorCatapult.setRunMode(CatapultConstants.Configuration.runMode)
        leftMotorCatapult.setZeroPowerBehavior(CatapultConstants.Configuration.zeroPowerBehavior)


        rightMotorCatapult = MotorEx(hardwareMap, CatapultConstants.Identification.rightMotorID)
        rightMotorCatapult.setInverted(CatapultConstants.Configuration.rightInverted)
        rightMotorCatapult.setRunMode(CatapultConstants.Configuration.runMode)
        rightMotorCatapult.setZeroPowerBehavior(CatapultConstants.Configuration.zeroPowerBehavior)
    }


    private fun setVelocity (velocity: AngularVelocity){
        val limitedVelocity=velocity.rps.coerceIn(-100.00,100.00)
        val velocityInTicks=limitedVelocity * 28.0
        rightMotorCatapult.velocity= velocityInTicks
        leftMotorCatapult.velocity= velocityInTicks


        }

    fun getVelocity(): AngularVelocity{
        return AngularVelocity(leftMotorCatapult.velocity/28.0)
    }

    private fun returnToOrigin(){
        rightMotorCatapult.setTargetPosition(CatapultConstants.Positions.returnPosition)
        rightMotorCatapult.setTargetPosition(CatapultConstants.Positions.returnPosition)
        leftMotorCatapult.setTargetPosition(CatapultConstants.Positions.returnPosition)
        leftMotorCatapult.setTargetPosition(CatapultConstants.Positions.returnPosition)
    }
    private fun shoot() {
         setVelocity(AngularVelocity(15.0))//la velocidad no esta definida
         rightMotorCatapult.setTargetPosition(CatapultConstants.Positions.shootPosition)
         leftMotorCatapult.setTargetPosition(CatapultConstants.Positions.shootPosition)
     }

    fun shootCMD () : Command {
        return InstantCommand({shoot()})
    }

}




