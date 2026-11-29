<!DOCTYPE html>
<html lang="en">
<head>
	<title>CNT 4714 Spring 2024 - Project 4 Enterprise System - Client</title>
	<style>
		body {background: black; text-align: center; font-family: Arial;}
		h1 {color:red; font-size:28pt;}
		h2 {color: cyan; font-size:24pt;}
		input [type="submit"] {color:green;}
		input {color:yellow; background:#665D1E; font-weight:bold; font-size: 16pt;}			
			input [type="reset"] {color: red;}
			p {color:white; font-size:13pt;}
			table{font-family: Verdana; border:3px solid black;}
			textarea {background: blue; color: white; font-family: Verdana; font-size: 15pt; width: 900px; 				height: 275px;}
			.highlight {color: red;}
			#bl {color: #708090;}
		thead th { background-color: red; color: #ffffff;}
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
		function executeData() {
			document.forms["commandForm"].submit();	
		}
	</script>
	<script>
        function trimTextarea() {
            var textarea = document.getElementById("cmd");
            textarea.value = textarea.value.trim();
        }
    </script>
</head>
<body onload=trimTextarea()>
	<h1>Welcome to the Spring 2024 Project 4 Enterprise System</h1>
	<h2>A Servlet/JSP-based Multi-tiered Enterprise Application Using A Tomcat Container</h2>
	<hr>
	<p class="main">You are connected to the Project 4 Enterprise System database as a <span class="highlight" >client-level</span> user.
	<br>
	Please enter any SQL query or update command in the box below. 
	<br/>
</p>
<form id="commandForm" name="commandForm" action="ClientUserApp" method="post">	
	<textarea id="cmd" name="sqlStatement" cols=60 rows=8 value=""> <%= request.getParameter("sqlStatement") %> </textarea><br>	
	<br>
	<input type="submit" value="Execute Command"  style="color: lime;" onclick="javascript:executeData();" /> &nbsp; &nbsp; &nbsp;
	<input type="reset" value="Reset Form" style="color:red;" onclick="javascript:eraseText();" /> &nbsp; &nbsp; &nbsp;
	<input type="button" value="Clear Results" onclick="javascript:eraseData();" />
</form>
<p class="main">  <br /> All execution results will appear below this line. </p>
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