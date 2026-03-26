import streamlit as st
import time
st.title("REGISTRATION FORM")
with st.form("my_form"):
    col1,col2=st.columns(2)
    with col1:
        st.text_input("enter a first name")
    with col2:
        st.text_input("enter a last name")
    mail=st.text_input("enter a mail")
    age=st.number_input("enter your age",min_value=1,max_value=100)
    address=st.text_area("enter your address")
    sumbit=st.form_submit_button("sumbit")