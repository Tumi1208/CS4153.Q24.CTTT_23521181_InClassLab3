package com.example.lab3;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class UserAdapter extends ArrayAdapter<User> {

    public UserAdapter(@NonNull Activity activity, @NonNull List<User> users) {
        super(activity, 0, users);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder viewHolder;

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.item_user, parent, false);

            viewHolder = new ViewHolder();
            viewHolder.textName = convertView.findViewById(R.id.textName);
            viewHolder.textHometown = convertView.findViewById(R.id.textHometown);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        User user = getItem(position);
        if (user != null) {
            viewHolder.textName.setText(user.getName());
            viewHolder.textHometown.setText(
                    getContext().getString(R.string.hometown_format, user.getHometown())
            );

            convertView.setOnClickListener(view ->
                    Toast.makeText(
                            getContext(),
                            getContext().getString(
                                    R.string.user_click_message,
                                    user.getName(),
                                    user.getHometown()
                            ),
                            Toast.LENGTH_SHORT
                    ).show()
            );
        }

        return convertView;
    }

    private static class ViewHolder {
        TextView textName;
        TextView textHometown;
    }
}
