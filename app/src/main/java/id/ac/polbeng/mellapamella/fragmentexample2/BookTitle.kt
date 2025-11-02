package id.ac.polbeng.mellapamella.fragmentexample2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.ac.polbeng.mellapamella.fragmentexample2.databinding.BookTitlesBinding

// Inherit from Fragment and implement View.OnClickListener
class BookTitle : Fragment(), View.OnClickListener {
    private var _binding: BookTitlesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BookTitlesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState) // It's good practice to call the super method
        binding.learnAp.setOnClickListener(this)
        binding.learnApWithKotlin.setOnClickListener(this)
        binding.minimumAp.setOnClickListener(this)
    }

    override fun onClick(v: View?) { // The parameter should be nullable (View?)
        var index = 0
        when(v?.id) { // Use safe call operator
            R.id.learn_ap -> {
                index = 0
            }
            R.id.learn_ap_with_kotlin -> {
                index = 1
            }
            R.id.minimum_ap -> {
                index = 2
            }
        }

        val activity = activity
        if (activity is Coordinator) { activity.onBookChanged(index)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
