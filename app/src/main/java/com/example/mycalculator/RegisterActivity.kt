package com.example.mycalculator

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class RegisterActivity : AppCompatActivity() {
    
    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var etBirthday: EditText
    private lateinit var btnSelectDate: Button
    private lateinit var calendarView: CalendarView
    private lateinit var calendarContainer: android.widget.FrameLayout
    private lateinit var etAddress: EditText
    private lateinit var etEmail: EditText
    private lateinit var cbTerms: CheckBox
    private lateinit var btnRegister: Button
    private lateinit var scrollView: ScrollView
    
    private var isCalendarVisible: Boolean = false
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        
        // Khởi tạo các view
        etFirstName = findViewById(R.id.et_first_name)
        etLastName = findViewById(R.id.et_last_name)
        rgGender = findViewById(R.id.rg_gender)
        etBirthday = findViewById(R.id.et_birthday)
        btnSelectDate = findViewById(R.id.btn_select_date)
        calendarContainer = findViewById(R.id.calendar_container)
        calendarView = findViewById(R.id.calendar_view)
        etAddress = findViewById(R.id.et_address)
        etEmail = findViewById(R.id.et_email)
        cbTerms = findViewById(R.id.cb_terms)
        btnRegister = findViewById(R.id.btn_register)
        scrollView = findViewById(R.id.scroll_view)
        
        // Thiết lập CalendarView ban đầu ẩn
        calendarContainer.visibility = View.GONE
        // Set ngày mặc định cho CalendarView
        calendarView.date = System.currentTimeMillis()
        
        // Xử lý nút Select để ẩn/hiện CalendarView
        btnSelectDate.setOnClickListener {
            toggleCalendar()
        }
        
        // Xử lý khi chọn ngày trên CalendarView
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            val selectedDate = dateFormat.format(calendar.time)
            etBirthday.setText(selectedDate)
            // Ẩn CalendarView sau khi chọn ngày
            toggleCalendar()
        }
        
        // Xử lý nút Register
        btnRegister.setOnClickListener {
            validateAndRegister()
        }
        
        // Reset màu nền khi người dùng bắt đầu nhập
        etFirstName.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(etFirstName)
        }
        etLastName.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(etLastName)
        }
        etBirthday.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(etBirthday)
        }
        etAddress.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(etAddress)
        }
        etEmail.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(etEmail)
        }
        
        rgGender.setOnCheckedChangeListener { _, _ ->
            // Khi chọn gender thì không cần đổi màu vì đã có RadioGroup
        }
    }
    
    private fun toggleCalendar() {
        isCalendarVisible = !isCalendarVisible
        if (isCalendarVisible) {
            calendarContainer.visibility = View.VISIBLE
            // Force invalidate để đảm bảo CalendarView được render
            calendarContainer.invalidate()
            calendarContainer.requestLayout()
            // Đợi layout render xong rồi mới scroll đến CalendarView
            scrollView.postDelayed({
                // Scroll để CalendarView hiển thị trong viewport
                val scrollY = scrollView.scrollY
                val calendarTop = calendarContainer.top
                val targetScroll = scrollY + calendarTop - scrollView.paddingTop
                scrollView.smoothScrollTo(0, targetScroll)
            }, 150) // Đợi 150ms để layout render xong
        } else {
            calendarContainer.visibility = View.GONE
        }
    }
    
    private fun validateAndRegister() {
        var isValid = true
        
        // Reset tất cả màu nền về mặc định trước khi kiểm tra
        resetAllBackgrounds()
        
        // Kiểm tra First Name
        if (etFirstName.text.toString().trim().isEmpty()) {
            setErrorBackgroundColor(etFirstName)
            isValid = false
        }
        
        // Kiểm tra Last Name
        if (etLastName.text.toString().trim().isEmpty()) {
            setErrorBackgroundColor(etLastName)
            isValid = false
        }
        
        // Kiểm tra Gender
        val selectedGenderId = rgGender.checkedRadioButtonId
        if (selectedGenderId == -1) {
            // Không có gender nào được chọn, đổi màu nền của RadioGroup (thông qua parent view)
            // Hoặc có thể đổi màu của từng RadioButton
            val rbMale: RadioButton = findViewById(R.id.rb_male)
            val rbFemale: RadioButton = findViewById(R.id.rb_female)
            setErrorBackgroundColor(rbMale)
            setErrorBackgroundColor(rbFemale)
            isValid = false
        }
        
        // Kiểm tra Birthday
        if (etBirthday.text.toString().trim().isEmpty()) {
            setErrorBackgroundColor(etBirthday)
            isValid = false
        }
        
        // Kiểm tra Address
        if (etAddress.text.toString().trim().isEmpty()) {
            setErrorBackgroundColor(etAddress)
            isValid = false
        }
        
        // Kiểm tra Email
        if (etEmail.text.toString().trim().isEmpty()) {
            setErrorBackgroundColor(etEmail)
            isValid = false
        }
        
        // Kiểm tra Terms of Use
        if (!cbTerms.isChecked) {
            setErrorBackgroundColor(cbTerms)
            isValid = false
        }
        
        if (isValid) {
            // Tất cả thông tin đã được điền, có thể xử lý đăng ký ở đây
            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
            // Có thể reset form hoặc chuyển màn hình
        } else {
            Toast.makeText(this, "Vui lòng điền đầy đủ thông tin!", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun setErrorBackgroundColor(view: View) {
        view.setBackgroundColor(Color.RED)
        if (view is EditText) {
            view.setTextColor(Color.WHITE)
        }
    }
    
    private fun resetBackgroundColor(view: View) {
        if (view is EditText) {
            view.setBackgroundResource(R.drawable.edit_text_border)
            view.setTextColor(Color.BLACK)
        } else if (view is RadioButton) {
            view.setBackgroundColor(Color.TRANSPARENT)
        } else if (view is CheckBox) {
            view.setBackgroundColor(Color.TRANSPARENT)
        }
    }
    
    private fun resetAllBackgrounds() {
        resetBackgroundColor(etFirstName)
        resetBackgroundColor(etLastName)
        resetBackgroundColor(etBirthday)
        resetBackgroundColor(etAddress)
        resetBackgroundColor(etEmail)
        val rbMale: RadioButton = findViewById(R.id.rb_male)
        val rbFemale: RadioButton = findViewById(R.id.rb_female)
        resetBackgroundColor(rbMale)
        resetBackgroundColor(rbFemale)
        resetBackgroundColor(cbTerms)
    }
}

