package com.mobileapplication.app

import android.media.MediaPlayer
import android.os.Bundle
import android.text.format.DateUtils
import android.view.View
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentMusicPlayerBinding

/** Experiment 14: plays and pauses music with MediaPlayer. */
class MusicPlayerFragment : Fragment(R.layout.fragment_music_player) {

    private var player: MediaPlayer? = null
    private var binding: FragmentMusicPlayerBinding? = null

    private val updateProgress = object : Runnable {
        override fun run() {
            render()
            if (player?.isPlaying == true) view?.postDelayed(this, 250)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentMusicPlayerBinding.bind(view).also { this.binding = it }
        val player = MediaPlayer.create(requireContext(), R.raw.sample_song) ?: return
        this.player = player

        binding.progress.max = player.duration
        binding.duration.text = formatTime(player.duration)
        savedInstanceState?.let { player.seekTo(it.getInt(KEY_POSITION)) }

        binding.playPause.setOnClickListener {
            if (player.isPlaying) player.pause() else player.start()
            updateProgress.run()
        }
        player.setOnCompletionListener {
            it.seekTo(0)
            render()
        }
        binding.progress.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(bar: SeekBar, position: Int, fromUser: Boolean) {
                if (fromUser) {
                    player.seekTo(position)
                    binding.elapsed.text = formatTime(position)
                }
            }

            override fun onStartTrackingTouch(bar: SeekBar) = Unit
            override fun onStopTrackingTouch(bar: SeekBar) = Unit
        })
        render()
    }

    private fun render() {
        val binding = binding ?: return
        val player = player ?: return
        val playing = player.isPlaying
        binding.playPause.setImageResource(if (playing) R.drawable.ic_pause else R.drawable.ic_play)
        binding.playPause.contentDescription = getString(if (playing) R.string.pause else R.string.play)
        val status = getString(if (playing) R.string.playing else R.string.paused)
        // Only set the text when it changes, so screen readers do not repeat it.
        if (binding.status.text.toString() != status) binding.status.text = status
        binding.progress.progress = player.currentPosition
        binding.elapsed.text = formatTime(player.currentPosition)
    }

    private fun formatTime(milliseconds: Int): String =
        DateUtils.formatElapsedTime(milliseconds / 1000L)

    /** Stop the sound when the user leaves the screen. */
    override fun onStop() {
        player?.let { if (it.isPlaying) it.pause() }
        render()
        super.onStop()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        player?.let { outState.putInt(KEY_POSITION, it.currentPosition) }
    }

    override fun onDestroyView() {
        view?.removeCallbacks(updateProgress)
        player?.release()
        player = null
        binding = null
        super.onDestroyView()
    }

    private companion object {
        const val KEY_POSITION = "position"
    }
}
