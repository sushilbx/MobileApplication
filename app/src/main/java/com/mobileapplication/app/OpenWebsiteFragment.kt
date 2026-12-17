package com.mobileapplication.app

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.core.content.getSystemService
import androidx.core.view.isInvisible
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentOpenWebsiteBinding

/** Experiment 15: opens a website inside the app with WebView. */
class OpenWebsiteFragment : Fragment(R.layout.fragment_open_website) {

    private var web: WebView? = null

    // Websites commonly need JavaScript; the app exposes no interface to it.
    @SuppressLint("SetJavaScriptEnabled")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentOpenWebsiteBinding.bind(view)
        val web = binding.web.also { this.web = it }
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true

        // The back button goes to the previous web page first.
        val goBack = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() = web.goBack()
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, goBack)

        web.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView, progress: Int) {
                binding.loading.progress = progress
                binding.loading.isInvisible = progress == 100
            }
        }
        web.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) =
                // Stay inside the app and ignore links meant for other apps.
                request.url.scheme !in listOf("http", "https")

            override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                binding.error.isVisible = false
            }

            override fun onReceivedError(
                view: WebView, request: WebResourceRequest, error: WebResourceError
            ) {
                if (request.isForMainFrame) binding.error.isVisible = true
            }

            override fun doUpdateVisitedHistory(view: WebView, url: String, isReload: Boolean) {
                goBack.isEnabled = view.canGoBack()
                if (!binding.address.hasFocus()) binding.address.setText(url)
            }
        }

        fun open() {
            val typed = binding.address.text.toString().trim()
            val url = if ("://" in typed) typed else "https://$typed"
            val valid = Patterns.WEB_URL.matcher(url).matches()
            binding.addressLayout.error = if (valid) null else getString(R.string.error_address)
            if (!valid) return
            binding.address.clearFocus()
            requireContext().getSystemService<InputMethodManager>()
                ?.hideSoftInputFromWindow(view.windowToken, 0)
            web.loadUrl(url)
        }

        binding.open.setOnClickListener { open() }
        binding.address.setOnEditorActionListener { _, action, _ ->
            (action == EditorInfo.IME_ACTION_GO).also { if (it) open() }
        }
        if (savedInstanceState == null || web.restoreState(savedInstanceState) == null) {
            web.loadUrl(getString(R.string.default_url))
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        web?.saveState(outState)
    }

    override fun onDestroyView() {
        web?.destroy()
        web = null
        super.onDestroyView()
    }
}
