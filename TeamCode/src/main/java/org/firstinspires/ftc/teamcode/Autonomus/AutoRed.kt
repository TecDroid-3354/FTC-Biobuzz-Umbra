package org.firstinspires.ftc.teamcode

import com.pedropathing.geometry.Pose
import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import com.seattlesolvers.solverslib.command.CommandOpMode
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.teamcode.utils.Alliance

@Autonomous(name = "Auto - Red", group = "Autonomous")
class AutoRed : CommandOpMode() {
    lateinit var controller: GamepadEx
    lateinit var robot: Robot

    override fun initialize() {
        super.reset()
        controller = GamepadEx(gamepad1)
        robot = Robot(Alliance.RED, hardwareMap, controller, telemetry)

        robot.initAuto(Pose(56.0, 8.0, Math.toRadians(90.0)))
    }

    override fun run() {
        super.run()
        robot.run()
    }

    override fun end() {
        robot.onEnd()
    }
}