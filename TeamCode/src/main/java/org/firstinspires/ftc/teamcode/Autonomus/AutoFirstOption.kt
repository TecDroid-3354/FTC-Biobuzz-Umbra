package org.firstinspires.ftc.teamcode.Autonomus

import com.seattlesolvers.solverslib.geometry.Pose2d
import com.seattlesolvers.solverslib.geometry.Rotation2d
import com.seattlesolvers.solverslib.geometry.Translation2d
import com.seattlesolvers.solverslib.trajectory.TrajectoryGenerator
import org.firstinspires.ftc.teamcode.subsystems.Subsystems.Chasis.TankDriveConstants

object AutoFirstOption {

    val trajectoryStartPoints = mutableListOf<Pose2d>()
    val secondTrajectoryPoints = mutableListOf<Pose2d>()
    val thirtdTrajectoryPoints = mutableListOf<Pose2d>()
    val fourthTrajectoryPoints = mutableListOf<Pose2d>()
    val fifthTrajectoryPoints = mutableListOf<Pose2d>()
    val sixthTrajectoryPoints =  mutableListOf<Pose2d>()
    val trajectoryEndPoints = mutableListOf<Pose2d>()
    init {

        trajectoryStartPoints. add(Pose2d(Translation2d(56.0,8.0 ), Rotation2d(90.0)))
        trajectoryStartPoints. add(Pose2d(Translation2d(84.91,22.89), Rotation2d(90.0)))

        secondTrajectoryPoints.add(Pose2d(Translation2d(84.91,22.89), Rotation2d(90.0)))
        secondTrajectoryPoints.add(Pose2d(Translation2d(135.36, 5.38), Rotation2d(185.0)))

        thirtdTrajectoryPoints.add(Pose2d(Translation2d(135.36, 5.38), Rotation2d(185.0)))
        thirtdTrajectoryPoints.add(Pose2d(Translation2d(6.14, 5.38), Rotation2d(270.0)))

        fourthTrajectoryPoints. add(Pose2d(Translation2d(6.14, 5.38), Rotation2d(270.0)))
        fourthTrajectoryPoints.add(Pose2d(Translation2d(45.59, 112.89), Rotation2d(67.0)))

        fifthTrajectoryPoints. add(Pose2d(Translation2d(45.59, 112.89), Rotation2d(67.0)))
        fifthTrajectoryPoints. add(Pose2d(Translation2d(58.81, 112.89), Rotation2d(360.0)))

        sixthTrajectoryPoints. add(Pose2d(Translation2d(58.81, 112.89), Rotation2d(360.0)))
        sixthTrajectoryPoints. add(Pose2d(Translation2d(58.81, 112.89), Rotation2d(270.0)))

        trajectoryEndPoints.add(Pose2d(Translation2d(58.81, 112.89), Rotation2d(270.0)))
        trajectoryEndPoints.add(Pose2d(Translation2d(8.63, 112.78), Rotation2d(180.0)))


    }
    object Trajectory {

        val trajectoryStart = TrajectoryGenerator.generateTrajectory(
            trajectoryStartPoints,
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
        val trajectoryFourth = TrajectoryGenerator.generateTrajectory(
            fourthTrajectoryPoints,
            TankDriveConstants.Autonomous.trajectoryConfig
        )

        val trajectoryFifth = TrajectoryGenerator.generateTrajectory(
            fifthTrajectoryPoints,
            TankDriveConstants.Autonomous.trajectoryConfig
        )
        val trajectorySixth = TrajectoryGenerator.generateTrajectory(
            sixthTrajectoryPoints,
            TankDriveConstants.Autonomous.trajectoryConfig
        )
        val trajectoryEnd = TrajectoryGenerator.generateTrajectory(
            trajectoryEndPoints,
            TankDriveConstants.Autonomous.trajectoryConfig)
    }

}