export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Bundle {
  id: string;
  channel: string;
  externalId: string;
  ratePercent?: number;
  accountId: string;
  riskBand: string;
  score?: number;
  note: string;
  branchCode: string;
  attempts?: number;
  createdAt: string;
  reference: string;
  approvedBy?: string;
  expiryDate: string;
  dueDate: string;
  region?: string;
  feeAmount: number;
  limitAmount: number;
  status?: string;
  productCode: string;
  updatedAt: string;
  currency?: string;
  amount: number;
  priority: number;
  active?: boolean;
  effectiveDate: string;
  customerId: string;
  term?: number;
  reasonCode: string;
}
