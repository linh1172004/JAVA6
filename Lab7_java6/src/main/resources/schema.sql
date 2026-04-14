-- Tao bang Categories
CREATE TABLE Categories (
    Id VARCHAR(50) NOT NULL PRIMARY KEY,
    Name NVARCHAR(100) NOT NULL
);

-- Tao bang Products
CREATE TABLE Products (
    Id VARCHAR(50) NOT NULL PRIMARY KEY,
    Name NVARCHAR(200) NOT NULL,
    Price FLOAT NOT NULL,
    Date DATE NOT NULL,
    CategoryId VARCHAR(50) NOT NULL,
    FOREIGN KEY (CategoryId) REFERENCES Categories(Id)
);

-- Tao bang AppUsers
CREATE TABLE AppUsers (
    Username VARCHAR(100) NOT NULL PRIMARY KEY,
    Password NVARCHAR(200) NOT NULL,
    Fullname NVARCHAR(200),
    Enabled BIT NOT NULL DEFAULT 1,
    Role VARCHAR(20) NOT NULL DEFAULT 'USER'
);

-- Du lieu mau Categories
INSERT INTO Categories VALUES ('CAT001', N'Điện tử');
INSERT INTO Categories VALUES ('CAT002', N'Thời trang');
INSERT INTO Categories VALUES ('CAT003', N'Thực phẩm');

-- Du lieu mau Products
INSERT INTO Products VALUES ('SP001', N'iPhone 15 Pro', 29990000, '2024-01-10', 'CAT001');
INSERT INTO Products VALUES ('SP002', N'Samsung Galaxy S24', 22990000, '2024-02-15', 'CAT001');
INSERT INTO Products VALUES ('SP003', N'Áo thun nam', 250000, '2024-03-01', 'CAT002');
INSERT INTO Products VALUES ('SP004', N'Gạo ST25 5kg', 120000, '2024-03-20', 'CAT003');

-- Du lieu mau AppUsers
INSERT INTO AppUsers VALUES ('admin@gmail.com', '123456', N'Quản trị viên', 1, 'ADMIN');
INSERT INTO AppUsers VALUES ('user@gmail.com', '123456', N'Người dùng', 1, 'USER');
