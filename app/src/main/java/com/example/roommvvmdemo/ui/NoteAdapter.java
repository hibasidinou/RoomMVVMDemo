package com.example.roommvvmdemo.ui;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.roommvvmdemo.R;
import com.example.roommvvmdemo.data.local.Note;
import java.util.*;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteHolder> {
    private List<Note> notes = new ArrayList<>();
    private OnItemClickListener clickListener;
    private OnItemLongClickListener longClickListener;

    public interface OnItemClickListener { void onItemClick(Note note); }
    public interface OnItemLongClickListener { void onItemLongClick(Note note); }

    public void setNotes(List<Note> notes) { this.notes = notes; notifyDataSetChanged(); }
    public void setOnItemClickListener(OnItemClickListener l) { this.clickListener = l; }
    public void setOnItemLongClickListener(OnItemLongClickListener l) { this.longClickListener = l; }

    @NonNull
    @Override
    public NoteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.note_item, parent, false);
        return new NoteHolder(itemView);
    }
    @Override
    public void onBindViewHolder(@NonNull NoteHolder holder, int position) {
        Note cur = notes.get(position);
        holder.tvTitle.setText(cur.getTitle());
        holder.tvDescription.setText(cur.getDescription());
    }
    @Override
    public int getItemCount() { return notes.size(); }

    class NoteHolder extends RecyclerView.ViewHolder {
        private final TextView tvTitle, tvDescription;
        public NoteHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            itemView.setOnClickListener(v -> { if(clickListener != null) clickListener.onItemClick(notes.get(getAdapterPosition())); });
            itemView.setOnLongClickListener(v -> { if(longClickListener != null) longClickListener.onItemLongClick(notes.get(getAdapterPosition())); return true; });
        }
    }
}