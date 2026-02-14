package com.eprog.ehospital.ui.admin.analitycs;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.databinding.FragmentAdminAnalitycsBinding;
import com.jjoe64.graphview.DefaultLabelFormatter;
import com.jjoe64.graphview.GraphView;
import com.jjoe64.graphview.LegendRenderer;
import com.jjoe64.graphview.helper.StaticLabelsFormatter;
import com.jjoe64.graphview.series.DataPoint;
import com.jjoe64.graphview.series.LineGraphSeries;

public class AnalitycsFragment extends Fragment {
    private FragmentAdminAnalitycsBinding binding;
    private Boolean state1 = true;
    LineGraphSeries<DataPoint> series1;
    LineGraphSeries<DataPoint> series2;
    GraphView graph;
    private Boolean state2 = false;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {


        binding = FragmentAdminAnalitycsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        graph = binding.graph;
        series1 = new LineGraphSeries<DataPoint>(new DataPoint[] {
                new DataPoint(0, 0),
                new DataPoint(2, 300),
                new DataPoint(4, 400),
                new DataPoint(6, 350),
                new DataPoint(8, 350),
                new DataPoint(10, 320),
                new DataPoint(12, 230),
                new DataPoint(14, 250),
                new DataPoint(16, 230),
                new DataPoint(18, 430),
                new DataPoint(20, 550),
                new DataPoint(22, 450),
                new DataPoint(24, 580)

        });

        series1.setTitle("Кількість пацієнтів");
        series1.setColor(Color.GREEN);
        series1.setDrawDataPoints(true);
        series1.setDataPointsRadius(10);
        series1.setThickness(8);
        series2 = new LineGraphSeries<DataPoint>(new DataPoint[] {
                new DataPoint(0, 0),
                new DataPoint(2, 250),
                new DataPoint(4, 350),
                new DataPoint(6, 450),
                new DataPoint(8, 400),
                new DataPoint(10, 350),
                new DataPoint(12, 300),
                new DataPoint(14, 250),
                new DataPoint(16, 370),
                new DataPoint(18, 450),
                new DataPoint(20, 230),
                new DataPoint(22, 343),
                new DataPoint(24, 453)

        });

        series2.setTitle("Кількість записів");
        series2.setColor(Color.BLUE);
        series2.setDrawDataPoints(true);
        series2.setDataPointsRadius(10);
        series2.setThickness(8);
        graph.addSeries(series1);
        StaticLabelsFormatter staticLabelsFormatter = new StaticLabelsFormatter(graph);
        graph.getLegendRenderer().setVisible(true);
        graph.getLegendRenderer().setAlign(LegendRenderer.LegendAlign.TOP);
        staticLabelsFormatter.setHorizontalLabels(new String[] {" ","01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});
        graph.getGridLabelRenderer().setLabelFormatter(staticLabelsFormatter);
// activate horizontal zooming and scrolling
        graph.getViewport().setScalable(true);

// activate horizontal scrolling
        graph.getViewport().setScrollable(true);

// activate horizontal and vertical zooming and scrolling
        graph.getViewport().setScalableY(true);

// activate vertical scrolling
        graph.getViewport().setScrollableY(true);
        binding.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!state1){
                    graph.addSeries(series1);
                    state1 = true;
                }else
                if (state1){
                    graph.removeSeries(series1);
                    state1 = false;
                }            }
        });
        binding.button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    if (!state2){
                        graph.addSeries(series2);
                        state2 = true;
                    }else
                    if (state2){
                        graph.removeSeries(series2);
                        state2 = false;
                    }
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
