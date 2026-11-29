<!DOCTYPE html>
<html lang="en">
<head>
	<title>CNT 4714 Spring 2024 - Project 4 Enterprise System - Root</title>
	<style>
		body {background: black; text-align: center; font-family: Arial;}
		h1 {color:yellow; font-size:28pt;}
		h2 {color: greenyellow; font-size:24pt;}
		input [type="submit"] {color:green;}
		input {color:yellow; background:#665D1E; font-weight:bold; font-size: 16pt;}			
			input [type="reset"] {color: red;}
			p {color:white; font-size:13pt;}
			table{font-family: Verdana; border:3px solid black;}
			textarea {background: blue; color: white; font-family: Verdana; font-size: 15pt; width: 900px;height: 275px;}
			.highlight {color: red;}
			#bl {color: #708090;}
			label {color:blue; font-size: 15px; font-weight: bold; margin-bottom: 5px;}
			form{background-color:gainsboro;}
		/* Style for header row */
		thead th {background-color: red; color: #ffffff;}
		table tr:nth-child(even) {background-color: #f2f2f2;}
		table tr:nth-child(odd) {background-color: #ffffff;}
	</style>
	<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"> </script>
	<script type="text/javascript">
		function eraseText() {
			//$("#cmd").remove();
			 // Get the textarea element by its ID
			 var textarea = document.getElementById("cmd");
      		// Set the value of the textarea to an empty string
     		 textarea.value = "";
		}
	</script>
	<script type="text/javascript">
		function eraseData() {
			$("#data").remove();
		}
	</script>
	<script type="text/javascript">
		function executeData(event) {
    event.preventDefault();
    document.forms["commandForm"].submit();   
}
	</script>
	<script>
		function enableSubmit() {
			var radioButtons = document.getElementsByName("fav_language");
			var submitButton = document.getElementById("submit");
			var isChecked = false;
		
			for (var i = 0; i < radioButtons.length; i++) {
				if (radioButtons[i].checked) {
					isChecked = true;
					break;
				}
			}
			submitButton.disabled = !isChecked;
		}
		</script>
		<script>
			function checkdvalue() {
				var SelectedValue = document.querySelector('input[name="fav_language"]:checked');
				if (SelectedValue) {
					//alert("Radio button is selected.");
					return true; // Allow form submission
				} else {
					//document.title = "Welcome to the Spring 2024 Project 4 Enterprise System";
					alert("Please select a radio button.");					
					this.eraseData();
					return false; // Prevent form submission
				}
			}
		</script>
</head>
<body  >
	<h1>Welcome to the Spring 2024 Project 4 Enterprise System</h1>
	<h2>A Servlet/JSP-based Multi-tiered Enterprise Application Using A Tomcat Container</h2>
	<hr>
	<p class="main">You are connected to the Project 4 Enterprise System database as an <span class="highlight" >accountant-level</span> user.
	<br> Please enter the operation you would like to perform from the list below.</br>
	</p>
<form id="commandForm" name="commandForm" action="AccountantUser" method="post" onsubmit="return checkdvalue()">
	<br>
	<table border="0" align =center>
		<tr align="left"><td> 
			<input type="radio" id="One" name="fav_language" value="One"  onclick="enableSubmit()"> 
			<label for="One">Get The Maxium Staus Value Of All Suppliers (Returns the Maxium Value)</label><br>
		</td></tr>
		<tr align="left"><td> 
			<input type="radio" id="Two" name="fav_language" value="Two" onclick="enableSubmit()">
			<label for="Two">Get The Total Weight Of All Parts (Returns the Sum)</label><br> 
		</td></tr>
		<tr align="left"><td> 
			<input type="radio" id="Three" name="fav_language" value="Three" onclick="enableSubmit()">
			<label for="Three">Get The Total Number Of Shipments (Returns the Current Number Of Shipments In Total)</label><br> 
		</td></tr>
		<tr align="left"><td> 
			<input type="radio" id="Four" name="fav_language" value="Four" onclick="enableSubmit()">
			<label for="Four">Get The Name and Number Of Workers Of The Job With The Most Workers (Returns Two Values)</label><br> 
		</td></tr>
		<tr align="left"><td> 
			<input type="radio" id="Five" name="fav_language" value="Five" onclick="enableSubmit()">
		<label for="Five">List the Name and Status Of Every Supplier (Returns the list of Supplier Names With Status)</label><br> 
		</td></tr>		
	</table>
	<br>	
	<br>
	<input type="submit" id="submit" value="Execute Command"  style="color: lime;"  onclick="alertuser();" />
	<input type="button" value="Clear Results" style="color:red;"  onclick="javascript:eraseData();" />
	<br>
	<br>
</form>
<p class="main"> <br/>All execution results will appear below this line.</p>
<hr>
<center>
<p>
<b class="main">Execution Results:</b><br>
<table id="data" border="1">
	<tr><th>Your Query Results</th></tr>	
	<tr><th bgcolor="blue"> </th></tr> 
	<tr><th align="left">
		<%= request.getAttribute("result") 
		%>
	</th>		
	</tr>
	<tr>
		<td>${executionResult}</td>
	</tr>	 
</table>
</p>
</center>
</body>
</html>