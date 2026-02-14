package com.eprog.ehospital.ui.help;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.databinding.HelpBinding;

public class HelpFragmentAdaptive extends Fragment {

    private HelpBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {


        binding = HelpBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        String url = ((MainActivity)getActivity()).help;
        binding.webHelp.loadUrl(url);
        binding.webHelp.getSettings().setJavaScriptEnabled(true);
        binding.webHelp.getSettings().setSupportZoom(true);
        binding.webHelp.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return false;
            }
        });
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}