package alejandro.ibanez.examenejercicio2bueno.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import alejandro.ibanez.examenejercicio2bueno.R;
import alejandro.ibanez.examenejercicio2bueno.models.DesconocidoModel;

public class DesconocidoAdapter extends RecyclerView.Adapter<DesconocidoAdapter.DesconocidoVH> {
    private List<DesconocidoModel> objects;
    private int resource;
    private Context context;

    public DesconocidoAdapter(List<DesconocidoModel> objects, int resource, Context context){
        this.objects = objects;
        this.resource = resource;
        this.context = context;
    }

    @NonNull
    @Override
    public DesconocidoAdapter.DesconocidoVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(context).inflate(resource, null);
        RecyclerView.LayoutParams lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        itemView.setLayoutParams(lp);
        return new DesconocidoVH(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull DesconocidoAdapter.DesconocidoVH holder, int position) {
        DesconocidoModel obj = objects.get(position);

        //Cambiar Atributos IMPORTANTE
        holder.lblAtributo1.setText(obj.getAtributo1());
        holder.lblAtributo2.setText(obj.getAtributo2());
        holder.lblAtributo3.setText(String.valueOf(obj.getAtributo3()));

        //Eliminar Si no tal borrar
        holder.btnAccion1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmarEliminar(holder.getBindingAdapterPosition()).show();
            }
        });
        holder.btnAccion2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                modificarDesconocido(obj).show();
            }
        });

    }

    private AlertDialog modificarDesconocido(DesconocidoModel obj){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.alert_update_titulo);
        builder.setCancelable(false);

        //Inflar vista del formulario
        View alertView = LayoutInflater.from(context).inflate(R.layout.desconocido_view_alert, null);

        //Obtener referencias a los campos
        EditText lbl1 = alertView.findViewById(R.id.txt1Alert);
        EditText lbl2 = alertView.findViewById(R.id.txt2Alert);
        EditText lbl3 = alertView.findViewById(R.id.txt3Alert);
        TextView lblInfo = alertView.findViewById(R.id.lblInfoAlert);
        builder.setView(alertView);

        //TextWatcher suposicion de que el campo a modificar sea el entero
        lbl3.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                //Aqui va la logica del TextWatcher, ejemplo las vueltas en simulacro,
                try{
                    String vueltasSTR = s.toString();
                    int vueltas = Integer.parseInt(vueltasSTR);
                    lblInfo.setText(String.valueOf(vueltas));

                    if (vueltas >= 100){
                        Toast.makeText(context, "NO SE PUEDE MAS DE 99", Toast.LENGTH_SHORT).show();
                    }

                } catch (Exception ignored) {
                    Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });

        //Rellenamos los campos con los datos actuales
        lbl1.setText(obj.getAtributo1());
        lbl2.setText(obj.getAtributo1());
        lbl3.setText(String.valueOf(obj.getAtributo3()));

        builder.setNegativeButton(R.string.cancel, null);

        builder.setPositiveButton(R.string.update, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //Obtener Valores
                String valor1 = lbl1.getText().toString();
                String valor2 = lbl2.getText().toString();
                String valor3STR = lbl3.getText().toString();

                //Validar
                if (!valor1.isEmpty() && !valor2.isEmpty() && !valor3STR.isEmpty()){
                    int valor3 = Integer.parseInt(valor3STR);

                    //Actualizar el objeto
                    obj.setAtributo1(valor1);
                    obj.setAtributo2(valor2);
                    obj.setAtributo3(valor3);
                    notifyItemChanged(objects.indexOf(obj));
                }
            }
        });
        return builder.create();
    }

    private AlertDialog confirmarEliminar(int posicion){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        //Configurar el titulo y mensaje
        builder.setTitle(R.string.alert_delete_titulo);
        builder.setMessage(R.string.alert_delete_mensaje);
        builder.setCancelable(true);
        builder.setNegativeButton(R.string.cancel, null);

        builder.setPositiveButton(R.string.delete, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                objects.remove(posicion);
                notifyItemRemoved(posicion);
                Toast.makeText(context, R.string.mensaje_eliminado, Toast.LENGTH_SHORT).show();
            }
        });
        return builder.create();
    }

    @Override
    public int getItemCount() {
        return objects.size();
    }

    public class DesconocidoVH extends RecyclerView.ViewHolder {
        TextView lblAtributo1;
        TextView lblAtributo2;
        TextView lblAtributo3;
        ImageButton btnAccion1;
        ImageButton btnAccion2;

        public DesconocidoVH(@NonNull View itemView){
            super(itemView);
            lblAtributo1 = itemView.findViewById(R.id.lblAtributo1ViewModel);
            lblAtributo2 = itemView.findViewById(R.id.lblAtributo2ViewModel);
            lblAtributo3 = itemView.findViewById(R.id.lblAtributo3ViewModel);
            btnAccion1 = itemView.findViewById(R.id.btnAccion1ViewModel);
            btnAccion2 = itemView.findViewById(R.id.btnAccion2ViewModel);
        }
    }
}
