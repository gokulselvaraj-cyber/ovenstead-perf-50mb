export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Document {
  id: string;
  updatedAt: string;
  customerId: string;
  reference?: string;
  ratePercent: number;
  dueDate: string;
  term?: number;
  limitAmount: number;
  externalId: string;
  reasonCode?: string;
  amount: number;
  approvedBy: string;
  attempts?: number;
  note: string;
  accountId: string;
  riskBand?: string;
  branchCode: string;
  feeAmount: number;
  score?: number;
  createdAt: string;
  effectiveDate: string;
  productCode?: string;
  status: string;
  currency: string;
  active?: boolean;
  expiryDate: string;
  region: string;
  priority?: number;
  channel: string;
}
