package cm.orange.configs

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class VpnConfigItem(
    val id: String,
    val name: String,
    val sni: String,
    val port: Int,
    val payload: String,
    val client: String
)

class ConfigAdapter(
    private var items: List<VpnConfigItem>,
    private val onClick: (VpnConfigItem) -> Unit,
    private val onLongClick: (VpnConfigItem) -> Unit
) : RecyclerView.Adapter<ConfigAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvMeta: TextView = view.findViewById(R.id.tvMeta)
        val tvPayload: TextView = view.findViewById(R.id.tvPayload)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_config, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name
        holder.tvMeta.text = "SNI: ${item.sni} • Port: ${item.port} • Client: ${item.client}"
        holder.tvPayload.text = item.payload
        holder.itemView.setOnClickListener { onClick(item) }
        holder.itemView.setOnLongClickListener { onLongClick(item); true }
    }

    override fun getItemCount(): Int = items.size

    fun update(newItems: List<VpnConfigItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
