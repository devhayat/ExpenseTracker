package com.hyt.expensetracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hyt.expensetracker.R;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<Expense> expenseList;

    public ExpenseAdapter(List<Expense> expenseList) {
        this.expenseList = expenseList;
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = expenseList.get(position);
        holder.expenseTitle.setText(expense.getTitle());
        holder.expenseCategory.setText(expense.getCategory());
        holder.expenseEmoji.setText(expense.getCategoryEmoji());

        // Format amount as currency
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());
        holder.expenseAmount.setText(currencyFormat.format(expense.getAmount()));

        // Format date
        if (expense.getTimestamp() != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            holder.expenseDate.setText(dateFormat.format(expense.getTimestamp()));
        } else {
            holder.expenseDate.setText("N/A");
        }

        // Optional: Set accent color based on category or amount
        // holder.expenseAmount.setTextColor(holder.itemView.getContext().getColor(R.color.accent_color_1));
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView expenseEmoji, expenseTitle, expenseCategory, expenseAmount, expenseDate;

        ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            expenseEmoji = itemView.findViewById(R.id.expense_emoji);
            expenseTitle = itemView.findViewById(R.id.expense_title);
            expenseCategory = itemView.findViewById(R.id.expense_category);
            expenseAmount = itemView.findViewById(R.id.expense_amount);
            expenseDate = itemView.findViewById(R.id.expense_date);
        }
    }
}
