package com.example.baithuchanh.fragment;

import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import com.example.baithuchanh.R;

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }
}
