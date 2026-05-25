package demo;

//transcation > 50000


List<Transcation> filtered = new ArrayList<>();

for(Transcation t : transactions) {
	
	if(t.getAmount() > 50000) {
		filtered.add(t);
	}
}


// Java 8 style

List<Transcation> filtred = transcation.stream()
     .filter(t -> t.getAmount() > 50000)
     .collect(Collectors.toList());



------------------

(parameters) -> expression

(a,b) -> a +b;