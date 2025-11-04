package com.example.listadotareas;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class TaskAdapter extends ArrayAdapter<Task> {

    private final MainActivity mainActivity;

    public TaskAdapter(Context context, ArrayList<Task> tasks, MainActivity mainActivity) {
        super(context, 0, tasks);
        this.mainActivity = mainActivity;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Task task = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_task, parent, false);
        }

        TextView textViewTaskDescription = convertView.findViewById(R.id.textViewTaskDescription);
        Button buttonCompleteTask = convertView.findViewById(R.id.buttonCompleteTask);
        Button buttonDeleteTask = convertView.findViewById(R.id.buttonDeleteTask);

        textViewTaskDescription.setText(task.getDescription());

        if (task.getStatus().equals("completada")) {
            textViewTaskDescription.setPaintFlags(textViewTaskDescription.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            textViewTaskDescription.setPaintFlags(textViewTaskDescription.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        buttonCompleteTask.setOnClickListener(v -> mainActivity.completeTask(task));
        buttonDeleteTask.setOnClickListener(v -> mainActivity.deleteTask(task));

        return convertView;
    }
}
