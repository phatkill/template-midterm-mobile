package com.example.template

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.template.databinding.ItemStudentBinding

class StudentAdapter(private val students: List<Student>) :
    RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(val binding: ItemStudentBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val binding = ItemStudentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StudentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.binding.apply {
            tvName.text = student.Name
            tvClass.text = student.Age

            // --- Đổ dữ liệu Giới tính ---
            if (student.Sex == "Nam") {
                rbMale.isChecked = true
            } else {
                rbFemale.isChecked = true
            }

            // --- Đổ dữ liệu Sở thích ---
            // Kiểm tra xem chuỗi Hobbies có chứa từ khóa không để tick Checkbox
            inCbGame.isChecked = student.Hobbies.contains("Chơi game")
            inCbMusic.isChecked = student.Hobbies.contains("Nghe nhạc")

            // Vô hiệu hóa tương tác trực tiếp trên CardView (để người dùng không bấm nhầm vào Radio/Checkbox)
            rbMale.isEnabled = false
            rbFemale.isEnabled = false
            inCbGame.isEnabled = false
            inCbMusic.isEnabled = false

            // Sửa (Click thường)
            root.setOnClickListener {
                onClick?.invoke(position)
                // Click thường không cần return true/false
            }

            // Xóa (Long Click)
            root.setOnLongClickListener {
                onLongClick?.invoke(position)
                true
            }

            // detail
            btnDetail.setOnClickListener {
                onDetaiClick?.invoke(position)
            }
        }
    }

    var onLongClick: ((Int) -> Unit)? = null

    var onDetaiClick: ((Int) -> Unit)? = null

    var onClick: ((Int) -> Unit)? = null

    override fun getItemCount(): Int = students.size
}