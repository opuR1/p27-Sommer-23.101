package com.example.p26_sommer_23101;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ChatsAdapter extends RecyclerView.Adapter<ChatsAdapter.ChatViewHolder> {

    private List<DriverChat> chatList;

    public ChatsAdapter(List<DriverChat> chatList) {
        this.chatList = chatList;
    }

    public void updateList(List<DriverChat> newList) {
        this.chatList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        DriverChat chat = chatList.get(position);
        holder.tvDriverName.setText(chat.getName());
        holder.tvLastMessage.setText(chat.getLastMessage());
        holder.ivDriverAvatar.setImageResource(chat.getAvatarResId());

        if (chat.getUnreadCount() > 0) {
            holder.tvUnreadCount.setText(String.valueOf(chat.getUnreadCount()));
            holder.tvUnreadCount.setVisibility(View.VISIBLE);
        } else {
            holder.tvUnreadCount.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(v.getContext(), ChatActivity.class);
            intent.putExtra("driver_name", chat.getName());
            intent.putExtra("driver_avatar", chat.getAvatarResId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return chatList.size();
    }

    static class ChatViewHolder extends RecyclerView.ViewHolder {
        ImageView ivDriverAvatar;
        TextView tvDriverName, tvLastMessage, tvUnreadCount;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            ivDriverAvatar = itemView.findViewById(R.id.ivDriverAvatar);
            tvDriverName = itemView.findViewById(R.id.tvDriverName);
            tvLastMessage = itemView.findViewById(R.id.tvLastMessage);
            tvUnreadCount = itemView.findViewById(R.id.tvUnreadCount);
        }
    }
}