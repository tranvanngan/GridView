package com.example.gridview
import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
class DogGridView (val activity: Activity, val listDog: List<DogModel>
):ArrayAdapter<DogModel>(activity, R.layout.layout_item, listDog)
{
    override fun getCount(): Int {
        return listDog.size
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {
        val view = activity.layoutInflater.inflate(R.layout.layout_item, null)
        val imgDog = view.findViewById<ImageView>(R.id.imgDog)
        if (listDog[position].imgDog != 0) {
            imgDog.setImageResource(listDog[position].imgDog)
        } else {
            Glide.with(activity).load(listDog[position].urlDog).into(imgDog)
        }
        val txtDogName = view.findViewById<TextView>(R.id.txtDogName)
        txtDogName.text = listDog[position].txtDogName

        return view

    }
}
