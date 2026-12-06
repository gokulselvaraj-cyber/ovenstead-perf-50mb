export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Settlement {
  id: string;
  currency: string;
  ratePercent: number;
  note?: string;
  priority: number;
  productCode: string;
  effectiveDate?: string;
  reference: string;
  reasonCode: string;
  feeAmount?: number;
  status: string;
  score: number;
  riskBand?: string;
  branchCode: string;
  limitAmount: number;
  region?: string;
  channel: string;
  customerId: string;
  dueDate?: string;
  approvedBy: string;
  accountId: string;
  externalId?: string;
  term: number;
  amount: number;
  attempts?: number;
  updatedAt: string;
  active: boolean;
  expiryDate?: string;
  createdAt: string;
}
