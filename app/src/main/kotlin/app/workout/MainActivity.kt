package app.workout

import android.app.Activity
import android.os.Bundle
import app.workout.ui.WorkoutViewHandle
import app.workout.ui.installWorkoutView

public class MainActivity : Activity() {
  private var handle: WorkoutViewHandle? = null

  public override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    handle = installWorkoutView(this)
  }

  public override fun onDestroy() {
    handle?.dispose()
    handle = null
    super.onDestroy()
  }
}
