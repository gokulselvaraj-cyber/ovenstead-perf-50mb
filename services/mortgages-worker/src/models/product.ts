export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Product {
  id: string;
  score: number;
  currency: string;
  externalId?: string;
  feeAmount: number;
  ratePercent: number;
  active?: boolean;
  riskBand: string;
  priority: number;
  region?: string;
  updatedAt: string;
  approvedBy: string;
  limitAmount?: number;
  productCode: string;
  accountId: string;
  effectiveDate?: string;
  note: string;
  createdAt: string;
  dueDate?: string;
  expiryDate: string;
  term: number;
  amount?: number;
  reference: string;
  reasonCode: string;
  status?: string;
  customerId: string;
  branchCode: string;
  attempts?: number;
  channel: string;
}
