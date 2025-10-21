namespace my.bookshop;

entity Books {
  key ID : UUID;
  title  : String(100);
  author : String(100);
  stock  : Integer;
  price  : Decimal(9,2);
}

entity Orders {
  key ID : UUID;
  book   : Association to Books;
  quantity : Integer;
  totalPrice : Decimal(9,2);
}