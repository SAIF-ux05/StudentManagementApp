package com.example.myapp2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GgAdapter extends RecyclerView.Adapter<GgAdapter.ViewHolder> {

    public Context context;
    public List<Etudiant> liste;

    public GgAdapter(Context context,List<Etudiant> liste) {
        this.context=context;
        this.liste=liste;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
         TextView id;
        TextView nom;
        TextView prenom;
        TextView date;


        public ViewHolder(View view) {
            super(view);


            id = (TextView) view.findViewById(R.id.lstid);
            nom = (TextView) view.findViewById(R.id.lstnom);
            prenom = (TextView) view.findViewById(R.id.lstprenom);
            date = (TextView) view.findViewById(R.id.lstdate);
        }


    }



    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.element_liste, viewGroup, false);

        return new ViewHolder(view);
    }


    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {
        Etudiant et=liste.get(position);

        viewHolder.id.setText(Integer.toString(et.getIdEtudiant()));
        viewHolder.nom.setText(et.getNomEtudiant());
        viewHolder.prenom.setText(et.getPrenomEtudiant());
        viewHolder.date.setText(et.getDateNais());

    }


    @Override
    public int getItemCount() {
        return liste.size();
    }
}