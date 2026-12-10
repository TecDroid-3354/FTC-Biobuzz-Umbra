package org.firstinspires.ftc.teamcode

import com.pedropathing.geometry.Pose
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import com.seattlesolvers.solverslib.command.CommandOpMode
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.teamcode.utils.Alliance

@Autonomous(name = "Auto - Blue", group = "Autonomous")
class AutoBlue : CommandOpMode() {
    lateinit var controller: GamepadEx
    lateinit var robot: Robot

    override fun initialize() {
        super.reset()
        controller = GamepadEx(gamepad2)
        robot = Robot(Alliance.RED, hardwareMap, controller, telemetry)

        robot.initAuto(Pose(81.9,133.1 , Math.toRadians(-90.0)))
    }

    override fun run() {
        super.run()
        robot.run()
    }

    override fun end() {
        robot.onEnd()
    }
}