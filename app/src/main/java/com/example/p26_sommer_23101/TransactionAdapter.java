package com.example.p26_sommer_23101;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {

    private List<Transaction> transactions;

    public TransactionAdapter() {
        this.transactions = new ArrayList<>();
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
        notifyDataSetChanged();
    }
    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
        notifyItemInserted(transactions.size() - 1);
    }

    public void addAllTransactions(List<Transaction> transactions) {
        this.transactions.addAll(transactions);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.transaction_item, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactions.get(position);
        holder.bind(transaction);
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    static class TransactionViewHolder extends RecyclerView.ViewHolder {
        private TextView tvAmount;
        private TextView tvDescription;
        private TextView tvDate;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDate = itemView.findViewById(R.id.tvDate);
        }

        public void bind(Transaction transaction) {
            tvAmount.setText(transaction.getFormattedAmount());
            tvDescription.setText(transaction.getDescription());
            tvDate.setText(transaction.getDate());

            // Устанавливаем цвет в зависимости от знака суммы
            if (transaction.isNegative()) {
                tvAmount.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.red));
            } else {
                tvAmount.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.green));
            }
        }
    }
}