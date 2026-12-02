package org.firstinspires.ftc.teamcode.Autonomous

import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.geometry.Pose2d
import com.seattlesolvers.solverslib.geometry.Rotation2d
import com.seattlesolvers.solverslib.geometry.Translation2d
import com.seattlesolvers.solverslib.trajectory.Trajectory
import com.seattlesolvers.solverslib.trajectory.TrajectoryGenerator
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.Chasis.TankDriveConstants

object AutoFirstOption {

    val trajectoryStartPoints = mutableListOf<Pose2d>()
    val secondTrajectoryPoints = mutableListOf<Pose2d>()
    val thirtdTrajectoryPoints = mutableListOf<Pose2d>()
    val trajectoryEndPoints = mutableListOf<Pose2d>()
    init {
        trajectoryStartPoints. add(Pose2d(Translation2d(69.8,0.0 ), Rotation2d(0.0)))
        trajectoryStartPoints. add(Pose2d(Translation2d(69.8,20.0), Rotation2d(0.0)))
    }
    object Trajectory{

        val trajectoryStart = TrajectoryGenerator.generateTrajectory(trajectoryStartPoints,
            TankDriveConstants.Autonomous.trajectoryConfig
        )
        val trajectorySecond = TrajectoryGenerator.generateTrajectory(
            secondTrajectoryPoints,
            TankDriveConstants.Autonomous.trajectoryConfig
        )

        val trajectoryThird = TrajectoryGenerator.generateTrajectory(
            thirtdTrajectoryPoints,
            TankDriveConstants.Autonomous.trajectoryConfig
        )
        val trajectoryEnd = TrajectoryGenerator.generateTrajectory(trajectoryEndPoints,
            TankDriveConstants.Autonomous.trajectoryConfig)
    }

}