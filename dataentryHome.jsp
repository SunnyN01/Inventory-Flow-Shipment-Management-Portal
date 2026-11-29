<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Spring 2024 Project 4 Enterprise System</title>
    <style>
        body {background: black; text-align: center; font-family: Arial, sans-serif; color: white;}
        h1 {color: red; font-size: 28pt;}
        h2 {color: cyan; font-size: 24pt;}
        blockquote {color: white; font-size: 15pt; text-align: left;}
        input { background:#665D1E; color: white; font-weight:bold; font-size: 16pt;}
			input [type="submit"] {color: lime;}
			input [type="reset"] {color: red;}
        input[type="record"] { color: lime;}
        input[type="clear"] {color: red;}
        p {color:white; font-size:13pt; text-align: center;}
        table{font-family: Verdana; border:3px solid yellow; margin: auto;}
        th, td {padding: 8px; text-align: center; color: lightblue;}
        textarea {background: blue; color: white; font-family: Verdana; font-size: 15pt; width: 900px; height: 275px;}
        .highlight {color: red;}
		#bl {color: #708090;}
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
    <h2>Data Entry Application</h2>
    <hr>
    <p class="main">You are connected to the Project 4 Enterprise System database as a <span class="highlight">data-entry-level</span> user.<br>
        Enter the data values in the form below to add a new record to the corresponding database table.
    </p>
    <hr>
    <blockquote>Suppliers Record Insert</blockquote>
    <form id="commandForm" name="commandForm" action="addSupplierRecord" method="post">
        <table>
            <tbody>
                <tr>  
                    <td>snum</td>
                    <td>sname</td>
                    <td>status</td>
                    <td>city</td>
                </tr>
                <tr>
                    <td><input id="snum" name="snum" type="text"></td>
                    <td><input id="sname" name="sname" type="text"></td>
                    <td><input id="sstatus" name="sstatus" type="text"></td>
                    <td><input id="scity" name="scity" type="text"></td>
                </tr>
            </tbody>
        </table>
            <input type="submit" style="color: lime;" value="Enter Supplier Record Into Database"  onclick="javascript:executeData();" /> &nbsp; &nbsp; &nbsp;
            <input type="reset" style="color:red;" value="Clear Data and Result" onclick="javascript:eraseText();" /> &nbsp; &nbsp; &nbsp;
    </form>
    <hr>
    <blockquote>Parts Record Insert</blockquote>
    <form id="commandForm" name="commandForm" action="addPartRecord" method="post">
        <table>
            <tbody>
                <tr>
                    <td>pnum</td>
                    <td>pname</td>
                    <td>color</td>
                    <td>weight</td>
                    <td>city</td>
                </tr>
                <tr>
                    <td><input id="pnum" name="pnum" type="text"></td>
                    <td><input id="pname" name="pname" type="text"></td>
                    <td><input id="pcolor" name="pcolor" type="text"></td>
                    <td><input id="pweight" name="pweight" type="text"></td>
                    <td><input id="pcity" name="pcity" type="text"></td>
                </tr>
            </tbody>
        </table>
            <input type="submit" style="color: lime;" value="Enter Part Record Into Database"  onclick="javascript:executeData();" /> &nbsp; &nbsp; &nbsp;
            <input type="reset" style="color:red;" value="Clear Data and Result" onclick="javascript:eraseText();" /> &nbsp; &nbsp; &nbsp;
    </form>
    <hr>
    <blockquote>Jobs Record Insert</blockquote>
    <form id="commandForm" name="commandForm" action="addJobRecord" method="post">
        <table>
            <tbody>
                <tr>
                    <td>jnum</td>
                    <td>jname</td>
                    <td>numworkers</td>
                    <td>city</td>
                </tr>
                <tr>
                    <td><input id="jnum" name="jnum" type="text"></td>
                    <td><input id="jname" name="jname" type="text"></td>
                    <td><input id="jnumworkers" name="jnumworkers" type="text"></td>
                    <td><input id="jcity" name="jcity" type="text"></td>
                </tr>
            </tbody>
        </table>
            <input type="submit" style="color: lime;" value="Enter Job Record Into Database"  onclick="javascript:executeData();" /> &nbsp; &nbsp; &nbsp;
            <input type="reset" style="color:red;" value="Clear Data and Result" onclick="javascript:eraseText();" /> &nbsp; &nbsp; &nbsp;
    </form>
    <hr>
    <blockquote>Shipment Record Insert</blockquote>
    <form id="commandForm" name="commandForm" action="addShipmentRecord" method="post">
        <table>
            <tbody>
                <tr>
                    <td>snum</td>
                    <td>pnum</td>
                    <td>jnum</td>
                    <td>quantity</td>
                </tr>
                <tr>
                    <td><input id="ship_snum" name="ship_snum" type="text"></td>
                    <td><input id="ship_pnum" name="ship_pnum" type="text"></td>
                    <td><input id="ship_jnum" name="ship_jnum" type="text"></td>
                    <td><input id="ship_quantity" name="ship_quantity" type="text"></td>
                </tr>
            </tbody>
        </table>
            <input type="submit" style="color: lime;" value="Enter Shipment Record Into Database"  onclick="javascript:executeData();" /> &nbsp; &nbsp; &nbsp;
            <input type="reset" style="color:red;"value="Clear Data and Result" onclick="javascript:eraseText();" /> &nbsp; &nbsp; &nbsp;
    </form>
    <hr>
    <p>
        <b class="main">Execution Results:</b><br>
        <table id="data" border="1">
            <tr><th>Your Query Results</th></tr>	
            <tr><th bgcolor="blue"></th></tr> 
            <tr><th align="left">
                <%= request.getAttribute("result")%>
            </th>		
            </tr>
            <tr>
                <td>${executionResult}</td>
            </tr>	 
        </table>
    </p>
</body>
</html>
