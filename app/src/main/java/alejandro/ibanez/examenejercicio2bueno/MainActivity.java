package alejandro.ibanez.examenejercicio2bueno;

import android.content.DialogInterface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;



import alejandro.ibanez.examenejercicio2bueno.databinding.ActivityMainBinding;
import alejandro.ibanez.examenejercicio2bueno.models.DesconocidoModel;
import alejandro.ibanez.examenejercicio2bueno.adapters.DesconocidoAdapter;

import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ArrayList<DesconocidoModel> listaDesconocida;
    private DesconocidoAdapter adapter;
    private RecyclerView.LayoutManager lm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        listaDesconocida = new ArrayList<>();
        adapter = new DesconocidoAdapter(listaDesconocida, R.layout.desconocido_view_model, this);
        lm = new LinearLayoutManager(this);

        //COnfiguracion del Recycler
        binding.contentMain.contenedorMain.setAdapter(adapter);
        binding.contentMain.contenedorMain.setLayoutManager(lm);


        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                crearDesconocido().show();
            }
        });
    }

    private AlertDialog crearDesconocido(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.alert_crear_titulo);
        builder.setCancelable(false);

        // Inflar vista personalizada del formulario
        View alertView = LayoutInflater.from(this).inflate(R.layout.desconocido_view_alert,null);

        //Obtener referencias de los campos del formulario
        EditText txt1 = alertView.findViewById(R.id.txt1Alert);
        EditText txt2 = alertView.findViewById(R.id.txt2Alert);
        EditText txt3 = alertView.findViewById(R.id.txt3Alert);
        TextView lblInfo = alertView.findViewById(R.id.lblInfoAlert);
        builder.setView(alertView);

        txt3.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                //Aqui va la logica del TextWatcher, ejemplo las vueltas en simulacro
                try{
                    String vueltasSTR = s.toString();
                    int vueltas = Integer.parseInt(vueltasSTR);
                    lblInfo.setText(String.valueOf(vueltasSTR.length()));

                    if (vueltas >= 100){
                        Toast.makeText(MainActivity.this, "NO SE PUEDE MAS DE 99", Toast.LENGTH_SHORT).show();
                    }

                } catch (Exception ignored) {
                    Toast.makeText(MainActivity.this, "Error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });


        builder.setNegativeButton(R.string.cancel, null);

        builder.setPositiveButton(R.string.create, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //Aqui va tu logica del examen

                //1.Obtener Valores de los campos
                String valor1 = txt1.getText().toString();
                String valor2 = txt2.getText().toString();
                String valor3STR = txt3.getText().toString();

                //2.Validar que los campos no esten vacion
                if (valor1.isEmpty() || valor2.isEmpty() || valor3STR.isEmpty()){
                    Toast.makeText(MainActivity.this, R.string.mensaje_campos_vacios, Toast.LENGTH_SHORT).show();
                    return;
                }
                //3.VALIDACIONES EXPECIFICAS DEL ECSAMEN MAS LOGICA
                int valor = Integer.parseInt(valor3STR);

                //4.Crear el objeto
                DesconocidoModel objeto = new DesconocidoModel(valor1,valor2,valor);

                //5.Añadir al inicio de la lista
                listaDesconocida.add(0,objeto);
                adapter.notifyItemInserted(0);
                Toast.makeText(MainActivity.this, R.string.mensaje_creado, Toast.LENGTH_SHORT).show();
            }
        });
        return builder.create();
    }
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(getString(R.string.key_list), listaDesconocida);
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);

        ArrayList<DesconocidoModel> auxiliar =
                (ArrayList<DesconocidoModel>) savedInstanceState.getSerializable(getString(R.string.key_list));

        listaDesconocida.addAll(auxiliar);

        adapter.notifyItemRangeInserted(0, listaDesconocida.size());
    }

}