package com.data;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FilePractice {
	public static void main(String... s) throws FileNotFoundException, IOException {

		   try{    
	             FileOutputStream fout=new FileOutputStream("D:\\testout.txt");    
	             fout.write(65);    
	             fout.close();    
	             System.out.println("success...");    
	            }catch(Exception e){System.out.println(e);}    
System.out.println();
		      }    
	
	}

