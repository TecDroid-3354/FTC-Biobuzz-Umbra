package org.firstinspires.ftc.teamcode.subsystems.Subsystems.Catapult

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.SubsystemBase
import com.seattlesolvers.solverslib.hardware.motors.MotorEx
import org.firstinspires.ftc.robotcore.external.navigation.Velocity
import org.firstinspires.ftc.teamcode.utils.AngularVelocity

   class Catapult(hardwareMap: HardwareMap): SubsystemBase() {
        private val rightMotorCatapult: MotorEx = MotorEx(hardwareMap, CatapultConstants.Identification.rightMotorID)
        private val leftMotorCatapult: MotorEx = MotorEx(hardwareMap, CatapultConstants.Identification.leftMotorID)

    init {
        leftMotorCatapult.setInverted(CatapultConstants.Configuration.leftInverted)
                leftMotorCatapult.setRunMode(CatapultConstants.Configuration.runMode)
                leftMotorCatapult.setZeroPowerBehavior(CatapultConstants.Configuration.zeroPowerBehavior)

                rightMotorCatapult.setInverted(CatapultConstants.Configuration.rightInverted)
                rightMotorCatapult.setRunMode(CatapultConstants.Configuration.runMode)
                rightMotorCatapult.setZeroPowerBehavior(CatapultConstants.Configuration.zeroPowerBehavior)
            }

     fun setVelocity(velocity: AngularVelocity){
         val limitedVelocity = velocity.rps.coerceIn(-100.00, 100.00)
         val velocityInTicks = limitedVelocity * 28.0
         rightMotorCatapult.velocity = velocityInTicks
         leftMotorCatapult.velocity = velocityInTicks
    }
    fun getVelocity(): AngularVelocity{
        return AngularVelocity(rightMotorCatapult.velocity/28.0)
    }


}
